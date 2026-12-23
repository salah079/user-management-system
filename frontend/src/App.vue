
<script setup>
import { ref, onMounted } from 'vue';
import api from './services/api';

const users = ref([]);
const username = ref('');
const email = ref('');
const editingId = ref(null);
const message = ref('');
const error = ref('');
const loading = ref(false);

// Read all users
const getUsers = async () => {
  loading.value = true;
  try {
    const response = await api.get('/users');
    users.value = response.data;
  } catch (err) {
    error.value = 'Failed to load users.';
    console.error(err);
  } finally {
    loading.value = false;
  }
};

// Create or update a user
const saveUser = async () => {
  message.value = '';
  error.value = '';

  if (!username.value.trim() || !email.value.trim()) {
    error.value = 'Please enter both username and email.';
    return;
  }

  const userData = {
    username: username.value,
    email: email.value
  };

  try {
    if (editingId.value !== null) {
      await api.put(`/users/${editingId.value}`, userData);
      message.value = 'User updated successfully!';
    } else {
      await api.post('/users', userData);
      message.value = 'User created successfully!';
    }

    username.value = '';
    email.value = '';
    editingId.value = null;

    await getUsers();
  } catch (err) {
    error.value = 'Operation failed. Please check the backend.';
    console.error(err);
  }
};

// Prepare a user for editing
const editUser = (user) => {
  editingId.value = user.id;
  username.value = user.username;
  email.value = user.email;
  message.value = '';
  error.value = '';
};

// Delete a user
const deleteUser = async (id) => {
  if (!confirm('Are you sure you want to delete this user?')) {
    return;
  }

  try {
    await api.delete(`/users/${id}`);
    message.value = 'User deleted successfully!';
    await getUsers();
  } catch (err) {
    error.value = 'Failed to delete user.';
    console.error(err);
  }
};

// Cancel editing
const cancelEdit = () => {
  editingId.value = null;
  username.value = '';
  email.value = '';
};

onMounted(getUsers);
</script>

<template>
  <div class="container">
    <h1>User Management System</h1>
    <p>Manage users using Vue, Axios, Spring Boot and MySQL.</p>

    <div class="form">
      <h2>{{ editingId !== null ? 'Update User' : 'Add New User' }}</h2>

      <input
        v-model="username"
        type="text"
        placeholder="Enter username"
      />

      <input
        v-model="email"
        type="email"
        placeholder="Enter email"
      />

      <button @click="saveUser">
        {{ editingId !== null ? 'Update User' : 'Add User' }}
      </button>

      <button
        v-if="editingId !== null"
        class="cancel"
        @click="cancelEdit"
      >
        Cancel
      </button>
    </div>

    <p v-if="message" class="success">{{ message }}</p>
    <p v-if="error" class="error">{{ error }}</p>
    <p v-if="loading">Loading users...</p>

    <h2>User List</h2>

    <button @click="getUsers">Refresh Users</button>

    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Username</th>
          <th>Email</th>
          <th>Actions</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="user in users" :key="user.id">
          <td>{{ user.id }}</td>
          <td>{{ user.username }}</td>
          <td>{{ user.email }}</td>
          <td>
            <button class="edit" @click="editUser(user)">
              Edit
            </button>

            <button class="delete" @click="deleteUser(user.id)">
              Delete
            </button>
          </td>
        </tr>
      </tbody>
    </table>

    <p v-if="!loading && users.length === 0">
      No users found.
    </p>
  </div>
</template>

<style>
body {
  margin: 0;
  font-family: Arial, sans-serif;
  background: #f2f5fa;
}

.container {
  max-width: 950px;
  margin: 40px auto;
  padding: 30px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 3px 12px #ddd;
}

h1 {
  color: #1769aa;
}

.form {
  padding: 20px;
  margin-bottom: 25px;
  background: #f2f5fa;
  border-radius: 8px;
}

input {
  display: block;
  width: 95%;
  padding: 12px;
  margin-bottom: 12px;
  border: 1px solid #ccc;
  border-radius: 5px;
}

button {
  background: #1769aa;
  color: white;
  border: none;
  padding: 10px 15px;
  margin: 4px;
  border-radius: 5px;
  cursor: pointer;
}

.edit {
  background: #e49b19;
}

.delete {
  background: #d93636;
}

.cancel {
  background: #777;
}

.success {
  color: green;
}

.error {
  color: red;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 15px;
}

th, td {
  padding: 12px;
  border: 1px solid #ddd;
  text-align: left;
}

th {
  background: #1769aa;
  color: white;
}
</style>
