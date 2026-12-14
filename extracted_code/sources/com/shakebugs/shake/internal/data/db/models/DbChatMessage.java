package com.shakebugs.shake.internal.data.db.models;

import A.B;
import Rh.C;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010¨\u0006/"}, d2 = {"Lcom/shakebugs/shake/internal/data/db/models/DbChatMessage;", "", User.JsonKeys.ID, "", "body", "synced", "", "failed", "read", "ticketId", "timestamp", "senderId", "(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "setBody", "(Ljava/lang/String;)V", "getFailed", "()I", "setFailed", "(I)V", "getId", "setId", "getRead", "setRead", "getSenderId", "setSenderId", "getSynced", "setSynced", "getTicketId", "setTicketId", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DbChatMessage {
    private String body;
    private int failed;
    private String id;
    private int read;
    private String senderId;
    private int synced;
    private String ticketId;
    private String timestamp;

    public DbChatMessage() {
        this(null, null, 0, 0, 0, null, null, null, 255, null);
    }

    public static /* synthetic */ DbChatMessage copy$default(DbChatMessage dbChatMessage, String str, String str2, int i10, int i11, int i12, String str3, String str4, String str5, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = dbChatMessage.id;
        }
        if ((i13 & 2) != 0) {
            str2 = dbChatMessage.body;
        }
        if ((i13 & 4) != 0) {
            i10 = dbChatMessage.synced;
        }
        if ((i13 & 8) != 0) {
            i11 = dbChatMessage.failed;
        }
        if ((i13 & 16) != 0) {
            i12 = dbChatMessage.read;
        }
        if ((i13 & 32) != 0) {
            str3 = dbChatMessage.ticketId;
        }
        if ((i13 & 64) != 0) {
            str4 = dbChatMessage.timestamp;
        }
        if ((i13 & 128) != 0) {
            str5 = dbChatMessage.senderId;
        }
        String str6 = str4;
        String str7 = str5;
        int i14 = i12;
        String str8 = str3;
        return dbChatMessage.copy(str, str2, i10, i11, i14, str8, str6, str7);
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
    public final int getSynced() {
        return this.synced;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFailed() {
        return this.failed;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRead() {
        return this.read;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTicketId() {
        return this.ticketId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    public final DbChatMessage copy(String id2, String body, int synced, int failed, int read, String ticketId, String timestamp, String senderId) {
        return new DbChatMessage(id2, body, synced, failed, read, ticketId, timestamp, senderId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DbChatMessage)) {
            return false;
        }
        DbChatMessage dbChatMessage = (DbChatMessage) other;
        return Intrinsics.areEqual(this.id, dbChatMessage.id) && Intrinsics.areEqual(this.body, dbChatMessage.body) && this.synced == dbChatMessage.synced && this.failed == dbChatMessage.failed && this.read == dbChatMessage.read && Intrinsics.areEqual(this.ticketId, dbChatMessage.ticketId) && Intrinsics.areEqual(this.timestamp, dbChatMessage.timestamp) && Intrinsics.areEqual(this.senderId, dbChatMessage.senderId);
    }

    public final String getBody() {
        return this.body;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final String getId() {
        return this.id;
    }

    public final int getRead() {
        return this.read;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final int getSynced() {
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
        int e10 = B.e(this.read, B.e(this.failed, B.e(this.synced, (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        String str3 = this.ticketId;
        int hashCode2 = (e10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timestamp;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.senderId;
        return hashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setFailed(int i10) {
        this.failed = i10;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setRead(int i10) {
        this.read = i10;
    }

    public final void setSenderId(String str) {
        this.senderId = str;
    }

    public final void setSynced(int i10) {
        this.synced = i10;
    }

    public final void setTicketId(String str) {
        this.ticketId = str;
    }

    public final void setTimestamp(String str) {
        this.timestamp = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DbChatMessage(id=");
        sb2.append(this.id);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", synced=");
        sb2.append(this.synced);
        sb2.append(", failed=");
        sb2.append(this.failed);
        sb2.append(", read=");
        sb2.append(this.read);
        sb2.append(", ticketId=");
        sb2.append(this.ticketId);
        sb2.append(", timestamp=");
        sb2.append(this.timestamp);
        sb2.append(", senderId=");
        return C.s(sb2, this.senderId, ')');
    }

    public DbChatMessage(String str, String str2, int i10, int i11, int i12, String str3, String str4, String str5) {
        this.id = str;
        this.body = str2;
        this.synced = i10;
        this.failed = i11;
        this.read = i12;
        this.ticketId = str3;
        this.timestamp = str4;
        this.senderId = str5;
    }

    public /* synthetic */ DbChatMessage(String str, String str2, int i10, int i11, int i12, String str3, String str4, String str5, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, (i13 & 2) != 0 ? null : str2, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12, (i13 & 32) != 0 ? null : str3, (i13 & 64) != 0 ? null : str4, (i13 & 128) != 0 ? null : str5);
    }
}
