FROM node:20.11.1 AS frontend-build
WORKDIR /app
COPY iheartworld/package*.json ./
RUN npm install
COPY iheartworld/ .
RUN npm run build -- --configuration production

FROM nginx:stable
COPY --from=frontend-build /app/dist/iheartworld/browser /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
