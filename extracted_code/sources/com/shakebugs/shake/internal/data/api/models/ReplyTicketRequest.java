package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import Rh.C;
import com.shakebugs.shake.chat.ChatNotification;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/ReplyTicketRequest;", "", "ticketId", "", "ticketType", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTicketId", "setTicketId", "getTicketType", "setTicketType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReplyTicketRequest {

    @a
    @c("message")
    private String message;

    @a
    @c(ChatNotification.ID)
    private String ticketId;

    @a
    @c("ticket_type")
    private String ticketType;

    public ReplyTicketRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ReplyTicketRequest copy$default(ReplyTicketRequest replyTicketRequest, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = replyTicketRequest.ticketId;
        }
        if ((i10 & 2) != 0) {
            str2 = replyTicketRequest.ticketType;
        }
        if ((i10 & 4) != 0) {
            str3 = replyTicketRequest.message;
        }
        return replyTicketRequest.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTicketId() {
        return this.ticketId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTicketType() {
        return this.ticketType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final ReplyTicketRequest copy(String ticketId, String ticketType, String message) {
        return new ReplyTicketRequest(ticketId, ticketType, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplyTicketRequest)) {
            return false;
        }
        ReplyTicketRequest replyTicketRequest = (ReplyTicketRequest) other;
        return Intrinsics.areEqual(this.ticketId, replyTicketRequest.ticketId) && Intrinsics.areEqual(this.ticketType, replyTicketRequest.ticketType) && Intrinsics.areEqual(this.message, replyTicketRequest.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTicketId() {
        return this.ticketId;
    }

    public final String getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        String str = this.ticketId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ticketType;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setTicketId(String str) {
        this.ticketId = str;
    }

    public final void setTicketType(String str) {
        this.ticketType = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReplyTicketRequest(ticketId=");
        sb2.append(this.ticketId);
        sb2.append(", ticketType=");
        sb2.append(this.ticketType);
        sb2.append(", message=");
        return C.s(sb2, this.message, ')');
    }

    public ReplyTicketRequest(String str, String str2, String str3) {
        this.ticketId = str;
        this.ticketType = str2;
        this.message = str3;
    }

    public /* synthetic */ ReplyTicketRequest(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
