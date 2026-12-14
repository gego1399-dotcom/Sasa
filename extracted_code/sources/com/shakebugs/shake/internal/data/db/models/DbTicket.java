package com.shakebugs.shake.internal.data.db.models;

import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J[\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\nHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006+"}, d2 = {"Lcom/shakebugs/shake/internal/data/db/models/DbTicket;", "", User.JsonKeys.ID, "", "screenshot", "time", "title", "type", "lastActivity", "syncedRead", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getLastActivity", "setLastActivity", "getScreenshot", "setScreenshot", "getSyncedRead", "()I", "setSyncedRead", "(I)V", "getTime", "setTime", "getTitle", "setTitle", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DbTicket {
    private String id;
    private String lastActivity;
    private String screenshot;
    private int syncedRead;
    private String time;
    private String title;
    private String type;

    public DbTicket() {
        this(null, null, null, null, null, null, 0, 127, null);
    }

    public static /* synthetic */ DbTicket copy$default(DbTicket dbTicket, String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dbTicket.id;
        }
        if ((i11 & 2) != 0) {
            str2 = dbTicket.screenshot;
        }
        if ((i11 & 4) != 0) {
            str3 = dbTicket.time;
        }
        if ((i11 & 8) != 0) {
            str4 = dbTicket.title;
        }
        if ((i11 & 16) != 0) {
            str5 = dbTicket.type;
        }
        if ((i11 & 32) != 0) {
            str6 = dbTicket.lastActivity;
        }
        if ((i11 & 64) != 0) {
            i10 = dbTicket.syncedRead;
        }
        String str7 = str6;
        int i12 = i10;
        String str8 = str5;
        String str9 = str3;
        return dbTicket.copy(str, str2, str9, str4, str8, str7, i12);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getScreenshot() {
        return this.screenshot;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLastActivity() {
        return this.lastActivity;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSyncedRead() {
        return this.syncedRead;
    }

    public final DbTicket copy(String id2, String screenshot, String time, String title, String type, String lastActivity, int syncedRead) {
        return new DbTicket(id2, screenshot, time, title, type, lastActivity, syncedRead);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DbTicket)) {
            return false;
        }
        DbTicket dbTicket = (DbTicket) other;
        return Intrinsics.areEqual(this.id, dbTicket.id) && Intrinsics.areEqual(this.screenshot, dbTicket.screenshot) && Intrinsics.areEqual(this.time, dbTicket.time) && Intrinsics.areEqual(this.title, dbTicket.title) && Intrinsics.areEqual(this.type, dbTicket.type) && Intrinsics.areEqual(this.lastActivity, dbTicket.lastActivity) && this.syncedRead == dbTicket.syncedRead;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLastActivity() {
        return this.lastActivity;
    }

    public final String getScreenshot() {
        return this.screenshot;
    }

    public final int getSyncedRead() {
        return this.syncedRead;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenshot;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.time;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lastActivity;
        return Integer.hashCode(this.syncedRead) + ((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLastActivity(String str) {
        this.lastActivity = str;
    }

    public final void setScreenshot(String str) {
        this.screenshot = str;
    }

    public final void setSyncedRead(int i10) {
        this.syncedRead = i10;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DbTicket(id=");
        sb2.append(this.id);
        sb2.append(", screenshot=");
        sb2.append(this.screenshot);
        sb2.append(", time=");
        sb2.append(this.time);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", lastActivity=");
        sb2.append(this.lastActivity);
        sb2.append(", syncedRead=");
        return f.j(sb2, this.syncedRead, ')');
    }

    public DbTicket(String str, String str2, String str3, String str4, String str5, String str6, int i10) {
        this.id = str;
        this.screenshot = str2;
        this.time = str3;
        this.title = str4;
        this.type = str5;
        this.lastActivity = str6;
        this.syncedRead = i10;
    }

    public /* synthetic */ DbTicket(String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? 0 : i10);
    }
}
