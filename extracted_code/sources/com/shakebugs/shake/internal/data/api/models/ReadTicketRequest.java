package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import Rh.C;
import com.shakebugs.shake.chat.ChatNotification;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/ReadTicketRequest;", "", "ticketId", "", "ticketType", "(Ljava/lang/String;Ljava/lang/String;)V", "getTicketId", "()Ljava/lang/String;", "setTicketId", "(Ljava/lang/String;)V", "getTicketType", "setTicketType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReadTicketRequest {

    @a
    @c(ChatNotification.ID)
    private String ticketId;

    @a
    @c("ticket_type")
    private String ticketType;

    /* JADX WARN: Multi-variable type inference failed */
    public ReadTicketRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ReadTicketRequest copy$default(ReadTicketRequest readTicketRequest, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = readTicketRequest.ticketId;
        }
        if ((i10 & 2) != 0) {
            str2 = readTicketRequest.ticketType;
        }
        return readTicketRequest.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTicketId() {
        return this.ticketId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTicketType() {
        return this.ticketType;
    }

    public final ReadTicketRequest copy(String ticketId, String ticketType) {
        return new ReadTicketRequest(ticketId, ticketType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadTicketRequest)) {
            return false;
        }
        ReadTicketRequest readTicketRequest = (ReadTicketRequest) other;
        return Intrinsics.areEqual(this.ticketId, readTicketRequest.ticketId) && Intrinsics.areEqual(this.ticketType, readTicketRequest.ticketType);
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
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setTicketId(String str) {
        this.ticketId = str;
    }

    public final void setTicketType(String str) {
        this.ticketType = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReadTicketRequest(ticketId=");
        sb2.append(this.ticketId);
        sb2.append(", ticketType=");
        return C.s(sb2, this.ticketType, ')');
    }

    public ReadTicketRequest(String str, String str2) {
        this.ticketId = str;
        this.ticketType = str2;
    }

    public /* synthetic */ ReadTicketRequest(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
