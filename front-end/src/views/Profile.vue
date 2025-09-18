<template>
  <div class="profile-container">
    <el-card class="profile-card">
      <template #header>
        <div class="card-header">
          <span>个人信息</span>
        </div>
      </template>
      
      <div class="profile-content">
        <!-- 头像区域 -->
        <div class="avatar-section">
          <el-avatar :size="100" :src="userInfo.avatar">
            {{ userInfo.username?.charAt(0) }}
          </el-avatar>
          <el-button 
            type="primary" 
            size="small" 
            @click="showAvatarDialog = true"
          >
            更改头像
          </el-button>
        </div>
        
        <!-- 用户信息 -->
        <div class="user-info">
          <el-form :model="userInfo" label-width="100px">
            <el-form-item label="用户名">
              <el-input 
                v-model="userInfo.username" 
                :disabled="!editingUsername"
                style="width: 300px"
              />
              <el-button 
                v-if="!editingUsername"
                type="text" 
                @click="editingUsername = true"
              >
                修改
              </el-button>
              <div v-else class="edit-buttons">
                <el-button type="primary" size="small" @click="updateUsername">
                  保存
                </el-button>
                <el-button size="small" @click="cancelEditUsername">
                  取消
                </el-button>
              </div>
            </el-form-item>
            
            <el-form-item label="邮箱">
              <el-input 
                v-model="userInfo.email" 
                disabled
                style="width: 300px"
              />
            </el-form-item>
            
            <el-form-item label="角色">
              <el-tag :type="userInfo.roleKey === 'ADMIN' ? 'danger' : 'primary'">
                {{ userInfo.roleKey === 'ADMIN' ? '管理员' : '学生' }}
              </el-tag>
            </el-form-item>
            
            <el-form-item label="状态">
              <el-tag :type="userInfo.status === 'ACTIVE' ? 'success' : 'danger'">
                {{ userInfo.status === 'ACTIVE' ? '正常' : '封禁' }}
              </el-tag>
            </el-form-item>
          </el-form>
        </div>
        
        <!-- 修改密码 -->
        <div class="password-section">
          <el-button type="warning" @click="showPasswordDialog = true">
            修改密码
          </el-button>
        </div>
      </div>
    </el-card>
    
    <!-- 头像修改对话框 -->
    <el-dialog
      v-model="showAvatarDialog"
      title="更改头像"
      width="400px"
    >
      <div class="avatar-upload">
        <el-upload
          class="avatar-uploader"
          action="#"
          :show-file-list="false"
          :before-upload="beforeAvatarUpload"
          :http-request="uploadAvatar"
        >
          <img v-if="avatarPreview" :src="avatarPreview" class="avatar-preview" />
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
        <p class="upload-tip">支持 PNG、JPG、JPEG 格式，建议尺寸 200x200</p>
      </div>
      <template #footer>
        <el-button @click="showAvatarDialog = false">取消</el-button>
        <el-button type="primary" @click="updateAvatar">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 修改密码对话框 -->
    <el-dialog
      v-model="showPasswordDialog"
      title="修改密码"
      width="400px"
    >
      <el-form :model="passwordForm" :rules="passwordRules" ref="passwordFormRef">
        <el-form-item label="新密码" prop="newPassword">
          <el-input
            v-model="passwordForm.newPassword"
            type="password"
            show-password
            placeholder="请输入新密码"
          />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="passwordForm.confirmPassword"
            type="password"
            show-password
            placeholder="请确认新密码"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showPasswordDialog = false">取消</el-button>
        <el-button type="primary" @click="updatePassword">确定修改</el-button>
      </template>
    </el-dialog>
    
    <!-- 底部信息 -->
    <div class="footer-info">
      <p>Made by sinv</p>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()

const userInfo = reactive({
  username: '',
  email: '',
  roleKey: '',
  status: '',
  avatar: ''
})

const editingUsername = ref(false)
const showAvatarDialog = ref(false)
const showPasswordDialog = ref(false)
const avatarPreview = ref('')
const passwordFormRef = ref()

const passwordForm = reactive({
  newPassword: '',
  confirmPassword: ''
})

const passwordRules = {
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 2, message: '密码长度不能小于2位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

onMounted(() => {
  // 初始化用户信息
  userInfo.username = userStore.user?.username || ''
  userInfo.email = userStore.user?.email || ''
  userInfo.roleKey = userStore.user?.roleKey || ''
  userInfo.status = userStore.user?.status || ''
  userInfo.avatar = userStore.user?.avatar || ''
})

const updateUsername = async () => {
  try {
    // 调用API更新用户名
    ElMessage.success('用户名更新成功')
    editingUsername.value = false
  } catch (error) {
    ElMessage.error('用户名更新失败')
  }
}

const cancelEditUsername = () => {
  editingUsername.value = false
  // 恢复原用户名
  userInfo.username = userStore.user?.username || ''
}

const beforeAvatarUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt2M = file.size / 1024 / 1024 < 2

  if (!isImage) {
    ElMessage.error('只能上传图片文件!')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过 2MB!')
    return false
  }
  
  // 预览图片
  const reader = new FileReader()
  reader.onload = (e) => {
    avatarPreview.value = e.target.result
  }
  reader.readAsDataURL(file)
  
  return false // 阻止自动上传
}

const uploadAvatar = () => {
  // 这里实现头像上传逻辑
}

const updateAvatar = async () => {
  try {
    // 调用API更新头像
    ElMessage.success('头像更新成功')
    showAvatarDialog.value = false
  } catch (error) {
    ElMessage.error('头像更新失败')
  }
}

const updatePassword = async () => {
  if (!passwordFormRef.value) return
  
  try {
    await passwordFormRef.value.validate()
    
    // 调用API更新密码
    ElMessage.success('密码修改成功')
    showPasswordDialog.value = false
    
    // 重置表单
    passwordForm.newPassword = ''
    passwordForm.confirmPassword = ''
  } catch (error) {
    ElMessage.error('密码修改失败')
  }
}
</script>

<style scoped>
.profile-container {
  max-width: 800px;
  margin: 0 auto;
}

.profile-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.profile-content {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
}

.user-info {
  flex: 1;
}

.edit-buttons {
  display: flex;
  gap: 10px;
  margin-left: 10px;
}

.password-section {
  text-align: center;
  padding-top: 20px;
  border-top: 1px solid #e6e6e6;
}

.avatar-upload {
  text-align: center;
}

.avatar-uploader {
  display: inline-block;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  line-height: 100px;
  text-align: center;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: border-color 0.3s;
}

.avatar-uploader-icon:hover {
  border-color: #409eff;
}

.avatar-preview {
  width: 100px;
  height: 100px;
  border-radius: 6px;
  object-fit: cover;
}

.upload-tip {
  margin-top: 10px;
  color: #999;
  font-size: 12px;
}

.footer-info {
  text-align: center;
  color: #999;
  font-size: 14px;
  margin-top: 40px;
}
</style>
