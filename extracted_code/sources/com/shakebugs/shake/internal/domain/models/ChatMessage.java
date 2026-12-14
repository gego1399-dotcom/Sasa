package com.shakebugs.shake.internal.domain.models;

import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\fJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012Jn\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010¨\u00061"}, d2 = {"Lcom/shakebugs/shake/internal/domain/models/ChatMessage;", "", User.JsonKeys.ID, "", "body", "synced", "", "failed", "ticketId", "timestamp", "senderId", "read", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBody", "()Ljava/lang/String;", "setBody", "(Ljava/lang/String;)V", "getFailed", "()Ljava/lang/Boolean;", "setFailed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getId", "setId", "getRead", "setRead", "getSenderId", "setSenderId", "getSynced", "setSynced", "getTicketId", "setTicketId", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/shakebugs/shake/internal/domain/models/ChatMessage;", "equals", "other", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChatMessage {
    private String body;
    private Boolean failed;
    private String id;
    private Boolean read;
    private String senderId;
    private Boolean synced;
    private String ticketId;
    private String timestamp;

    public ChatMessage() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ ChatMessage copy$default(ChatMessage chatMessage, String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatMessage.id;
        }
        if ((i10 & 2) != 0) {
            str2 = chatMessage.body;
        }
        if ((i10 & 4) != 0) {
            bool = chatMessage.synced;
        }
        if ((i10 & 8) != 0) {
            bool2 = chatMessage.failed;
        }
        if ((i10 & 16) != 0) {
            str3 = chatMessage.ticketId;
        }
        if ((i10 & 32) != 0) {
            str4 = chatMessage.timestamp;
        }
        if ((i10 & 64) != 0) {
            str5 = chatMessage.senderId;
        }
        if ((i10 & 128) != 0) {
            bool3 = chatMessage.read;
        }
        String str6 = str5;
        Boolean bool4 = bool3;
        String str7 = str3;
        String str8 = str4;
        return chatMessage.copy(str, str2, bool, bool2, str7, str8, str6, bool4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getSynced() {
        return this.synced;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getFailed() {
        return this.failed;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTicketId() {
        return this.ticketId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getRead() {
        return this.read;
    }

    public final ChatMessage copy(String id2, String body, Boolean synced, Boolean failed, String ticketId, String timestamp, String senderId, Boolean read) {
        return new ChatMessage(id2, body, synced, failed, ticketId, timestamp, senderId, read);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return Intrinsics.areEqual(this.id, chatMessage.id) && Intrinsics.areEqual(this.body, chatMessage.body) && Intrinsics.areEqual(this.synced, chatMessage.synced) && Intrinsics.areEqual(this.failed, chatMessage.failed) && Intrinsics.areEqual(this.ticketId, chatMessage.ticketId) && Intrinsics.areEqual(this.timestamp, chatMessage.timestamp) && Intrinsics.areEqual(this.senderId, chatMessage.senderId) && Intrinsics.areEqual(this.read, chatMessage.read);
    }

    public final String getBody() {
        return this.body;
    }

    public final Boolean getFailed() {
        return this.failed;
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getRead() {
        return this.read;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final Boolean getSynced() {
        return this.synced;
    }

    public final String getTicketId() {
        return this.ticketId;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.body;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.synced;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.failed;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.ticketId;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timestamp;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderId;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool3 = this.read;
        return hashCode7 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setFailed(Boolean bool) {
        this.failed = bool;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setRead(Boolean bool) {
        this.read = bool;
    }

    public final void setSenderId(String str) {
        this.senderId = str;
    }

    public final void setSynced(Boolean bool) {
        this.synced = bool;
    }

    public final void setTicketId(String str) {
        this.ticketId = str;
    }

    public final void setTimestamp(String str) {
        this.timestamp = str;
    }

    public String toString() {
        return "ChatMessage(id=" + this.id + ", body=" + this.body + ", synced=" + this.synced + ", failed=" + this.failed + ", ticketId=" + this.ticketId + ", timestamp=" + this.timestamp + ", senderId=" + this.senderId + ", read=" + this.read + ')';
    }

    public ChatMessage(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, Boolean bool3) {
        this.id = str;
        this.body = str2;
        this.synced = bool;
        this.failed = bool2;
        this.ticketId = str3;
        this.timestamp = str4;
        this.senderId = str5;
        this.read = bool3;
    }

    public /* synthetic */ ChatMessage(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : bool3);
    }
}
