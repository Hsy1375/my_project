<template>
  <div class="app-layout">
    <!-- 侧边栏 -->
    <aside class="sidebar">
      <div class="logo-section">
        <img 
          src="@/assets/logo.png" 
          alt="Logo" 
          class="logo-img"
        />
        <span class="logo-text">番茄医疗助手</span>
      </div>
      <button class="new-chat-button" @click="newChat">
        <span class="btn-icon">+</span>
        新会话
      </button>
    </aside>

    <!-- 主内容区 -->
    <main class="main-content">
      <div class="chat-container">
        <!-- 消息列表 -->
        <div ref="messaggListRef" class="message-list">
          <!-- 欢迎消息 -->
          <div v-if="messages.length === 0" class="welcome">
            <div class="welcome-icon">🤖</div>
            <p class="welcome-text">您好！我是楚壕医疗助手，有什么可以帮助您的吗？</p>
          </div>

          <!-- 消息 -->
          <div
            v-for="(msg, index) in messages"
            :key="index"
            class="message"
            :class="msg.isUser ? 'user-message' : 'bot-message'"
          >
            <!-- 头像（圆形） -->
            <div class="avatar">
              <img 
                :src="msg.isUser ? userAvatar : botAvatar " 
                :alt="msg.isUser ? '用户' : '助手'"
                class="avatar-img"
              />
            </div>

            <!-- 消息内容 -->
            <div class="message-content">
              <div class="message-text" v-html="convertStreamOutput(msg.content)"></div>
              
              <!-- 加载动画 -->
              <div v-if="msg.isTyping" class="typing">
                <span class="dot"></span>
                <span class="dot"></span>
                <span class="dot"></span>
              </div>
            </div>
          </div>
        </div>

        <!-- 输入框 -->
        <div class="input-container">
          <input
            v-model="inputMessage"
            type="text"
            class="input-field"
            placeholder="输入您的问题..."
            :disabled="isSending"
            @keyup.enter="sendMessage"
          />
          <button 
            class="send-btn" 
            :disabled="isSending || !inputMessage.trim()"
            @click="sendMessage"
          >
            <span v-if="!isSending">发送</span>
            <span v-else class="loading">...</span>
          </button>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { onMounted, ref, watch, nextTick } from 'vue'
import axios from 'axios'
import { v4 as uuidv4 } from 'uuid'
import userAvatar from '@/assets/avatar-user.png'
import botAvatar from '@/assets/avatar-bot.png'

const messaggListRef = ref()
const isSending = ref(false)
const uuid = ref()
const inputMessage = ref('')
const messages = ref([])

onMounted(() => {
  initUUID()
  hello()
})

watch(messages, () => {
  nextTick(() => scrollToBottom())
}, { deep: true })

const scrollToBottom = () => {
  if (messaggListRef.value) {
    messaggListRef.value.scrollTop = messaggListRef.value.scrollHeight
  }
}

const hello = () => {
  sendRequest('你好')
}

const sendMessage = () => {
  if (inputMessage.value.trim()) {
    sendRequest(inputMessage.value.trim())
    inputMessage.value = ''
  }
}

const sendRequest = (message) => {
  isSending.value = true

  const userMsg = {
    isUser: true,
    content: message,
    isTyping: false,
    isThinking: false,
  }

  if (messages.value.length > 0) {
    messages.value.push(userMsg)
  }

  const botMsg = {
    isUser: false,
    content: '',
    isTyping: true,
    isThinking: false,
  }
  messages.value.push(botMsg)

  const lastMsg = messages.value[messages.value.length - 1]
  scrollToBottom()

  axios
    .post('/api/fanqie/chat', {
      memoryId: uuid.value,
      message,
    }, {
      responseType: 'stream',
      onDownloadProgress: (e) => {
        const fullText = e.event.target.responseText
        let newText = fullText.substring(lastMsg.content.length)
        lastMsg.content += newText
        scrollToBottom()
      },
    })
    .then(() => {
      messages.value.at(-1).isTyping = false
      isSending.value = false
    })
    .catch((error) => {
      console.error('流式错误:', error)
      messages.value.at(-1).content = '请求失败，请重试'
      messages.value.at(-1).isTyping = false
      isSending.value = false
    })
}

const initUUID = () => {
  let storedUUID = localStorage.getItem('user_uuid')
  if (!storedUUID) {
    storedUUID = uuidToNumber(uuidv4())
    localStorage.setItem('user_uuid', storedUUID)
  }
  uuid.value = storedUUID
}

const uuidToNumber = (uuid) => {
  let number = 0
  for (let i = 0; i < uuid.length && i < 6; i++) {
    const hexValue = uuid[i]
    number = number * 16 + (parseInt(hexValue, 16) || 0)
  }
  return number % 1000000
}

const convertStreamOutput = (output) => {
  return output
    // 1. 先去掉所有 ** 加粗标记（核心！）
    .replace(/\*\*(.*?)\*\*/g, '$1')
    // 2. 转义特殊字符，防止安全问题
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    // 3. 处理换行、缩进
    .replace(/\n/g, '<br>')
    .replace(/\t/g, '&nbsp;&nbsp;&nbsp;&nbsp;');
}

const newChat = () => {
  localStorage.removeItem('user_uuid')
  window.location.reload()
}
</script>

<style scoped>
/* 基础布局 */
.app-layout {
  display: flex;
  height: 100vh;
  background: #fafbfc;
}

/* 侧边栏 */
.sidebar {
  width: 220px;
  background: #ffffff;
  padding: 24px 16px;
  display: flex;
  flex-direction: column;
  align-items: center;
  border-right: 1px solid #eee;
}

.logo-section {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.logo-img {
  width: 56px;
  height: 56px;
  border-radius: 50%;  /* 头像圆形 */
  object-fit: cover;   /* 保持比例填充 */
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.logo-text {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-top: 12px;
}

.new-chat-button {
  width: 100%;
  margin-top: 24px;
  padding: 12px 16px;
  background: #fff;
  border: 1px solid #ddd;
  border-radius: 8px;
  cursor: pointer;
  font-size: 14px;
  color: #666;
  transition: all 0.2s;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
}

.new-chat-button:hover {
  background: #f5f5f5;
  border-color: #ccc;
}

.btn-icon {
  font-size: 18px;
  font-weight: 500;
}

/* 主内容区 */
.main-content {
  flex: 1;
  padding: 20px;
  overflow: hidden;
}

.chat-container {
  display: flex;
  flex-direction: column;
  height: 100%;
  max-width: 900px;
  margin: 0 auto;
}

/* 消息列表 */
.message-list {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #fff;
  border-radius: 12px;
  border: 1px solid #eee;
  margin-bottom: 16px;
}

/* 欢迎消息 */
.welcome {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #888;
}

.welcome-icon {
  font-size: 48px;
  margin-bottom: 16px;
}

.welcome-text {
  font-size: 15px;
  text-align: center;
}

/* 消息样式 */
.message {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}

.user-message {
  flex-direction: row-reverse;
}

.bot-message {
  flex-direction: row;
}

/* 头像（核心：圆形） */
.avatar {
  flex-shrink: 0;
}

.avatar-img {
  width: 40px;
  height: 40px;
  border-radius: 50%;     /* 圆形关键代码 */
  object-fit: cover;     /* 保持比例填充 */
  border: 2px solid #f0f0f0;
}

/* 消息内容 */
.message-content {
  max-width: 75%;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.message-text {
  padding: 12px 16px;
  border-radius: 12px;
  font-size: 14px;
  line-height: 1.6;
  word-break: break-word;
  white-space: pre-line;
}

.user-message .message-text {
  background: #e8f5e9;   /* 柔和绿色 */
  color: #333;
  border-bottom-right-radius: 4px;
}

.bot-message .message-text {
  background: #f5f5f5;   /* 浅灰色 */
  color: #333;
  border-bottom-left-radius: 4px;
}

/* 加载动画 */
.typing {
  display: flex;
  gap: 4px;
  padding-left: 8px;
}

.dot {
  width: 8px;
  height: 8px;
  background: #bbb;
  border-radius: 50%;
  animation: bounce 1.4s infinite ease-in-out both;
}

.dot:nth-child(1) { animation-delay: -0.32s; }
.dot:nth-child(2) { animation-delay: -0.16s; }

@keyframes bounce {
  0%, 80%, 100% { transform: scale(0.6); opacity: 0.4; }
  40% { transform: scale(1); opacity: 1; }
}

/* 输入框 */
.input-container {
  display: flex;
  gap: 12px;
}

.input-field {
  flex: 1;
  padding: 14px 18px;
  border: 1px solid #ddd;
  border-radius: 24px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.2s;
}

.input-field:focus {
  border-color: #81c784;
}

.input-field:disabled {
  background: #fafafa;
}

.send-btn {
  padding: 14px 24px;
  background: #81c784;
  color: #fff;
  border: none;
  border-radius: 24px;
  font-size: 14px;
  cursor: pointer;
  transition: background 0.2s;
}

.send-btn:hover:not(:disabled) {
  background: #66bb6a;
}

.send-btn:disabled {
  background: #ccc;
  cursor: not-allowed;
}

/* 响应式 */
@media (max-width: 768px) {
  .app-layout {
    flex-direction: column;
  }

  .sidebar {
    width: 100%;
    flex-direction: row;
    justify-content: space-between;
    padding: 12px 16px;
    border-right: none;
    border-bottom: 1px solid #eee;
  }

  .logo-section {
    flex-direction: row;
    align-items: center;
  }

  .logo-img {
    width: 40px;
    height: 40px;
  }

  .logo-text {
    font-size: 16px;
    margin-top: 0;
    margin-left: 12px;
  }

  .new-chat-button {
    width: auto;
    margin-top: 0;
    padding: 8px 16px;
  }

  .message-content {
    max-width: 85%;
  }

  .avatar-img {
    width: 36px;
    height: 36px;
  }
}
</style>