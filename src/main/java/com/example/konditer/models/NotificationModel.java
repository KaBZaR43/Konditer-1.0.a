package com.example.konditer.models;

import org.json.JSONException;
import org.json.JSONObject;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class NotificationModel {
    private long id;
    private String title;
    private String body;
    private LocalDateTime timestamp;
    private boolean isRead;

    public NotificationModel(long id, String title, String body, LocalDateTime timestamp, boolean isRead) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.timestamp = timestamp;
        this.isRead = isRead;
    }

    public static NotificationModel fromJson(JSONObject jsonObject) throws JSONException {
        try {
            return new NotificationModel(
                    jsonObject.getLong("id"),                 // ID
                    jsonObject.getString("title"),            // Заголовок
                    jsonObject.getString("body"),             // Тело уведомления
                    LocalDateTime.parse(jsonObject.getString("timestamp")), // Дата-время (ISO-формат)
                    jsonObject.getBoolean("isRead")           // Прочитано или нет
            );
        } catch (JSONException | DateTimeParseException e) {
            throw new JSONException("Ошибка при обработке JSON-объекта: " + e.getMessage()); // Обрабатываем исключение и возвращаем JSONException
        }
    }

    public JSONObject toJson() {
        try {
            return new JSONObject()
                    .put("id", this.id)
                    .put("title", this.title)
                    .put("body", this.body)
                    .put("timestamp", this.timestamp.toString())
                    .put("isRead", this.isRead);
        } catch (JSONException e) {
            // Обработать ошибку или вернуть null в случае неудачи
            e.printStackTrace();
            return null;
        }
    }

    // equals и hashCode методы для корректной работы DiffUtil
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationModel)) return false;
        NotificationModel that = (NotificationModel) o;
        return id == that.id && isRead == that.isRead && title.equals(that.title) && body.equals(that.body) && timestamp.equals(that.timestamp);
    }

    @Override
    public int hashCode() {
        int result = Long.hashCode(id);
        result = 31 * result + title.hashCode();
        result = 31 * result + body.hashCode();
        result = 31 * result + timestamp.hashCode();
        result = 31 * result + Boolean.hashCode(isRead);
        return result;
    }

    // Getters и setters (если понадобится доступ к полям извне)
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setIsRead(boolean read) {
        isRead = read;
    }
}