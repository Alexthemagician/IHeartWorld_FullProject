export default {
  auth: {
    domain: "dev-u4k7xup0c3hwxmb4.us.auth0.com",
    clientId: "FXK6XzX1pvFlxnmaZnoLJoCcnhw20wwq",
    authorizationParams: {
      redirect_uri: "https://iheart-world.com",
      audience: 'https://iheart-world.com/api',
    },
  },
  httpInterceptor: {
    allowedList: [
      'https://iheart-world.com/api/userPosts/**',
      'https://iheart-world.com/api/profile'
    ],
  },
}
