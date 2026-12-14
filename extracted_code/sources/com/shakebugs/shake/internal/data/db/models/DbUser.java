package com.shakebugs.shake.internal.data.db.models;

import A.AbstractC0032a;
import Rh.C;
import h1.AbstractC3533l;
import io.sentry.protocol.User;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JI\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000f¨\u0006'"}, d2 = {"Lcom/shakebugs/shake/internal/data/db/models/DbUser;", "", User.JsonKeys.ID, "", "userId", "", "endUserId", "metadata", "", "isSynced", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)V", "getEndUserId", "()Ljava/lang/String;", "setEndUserId", "(Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "()Z", "setSynced", "(Z)V", "getMetadata", "()Ljava/util/Map;", "setMetadata", "(Ljava/util/Map;)V", "getUserId", "setUserId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DbUser {
    private String endUserId;
    private int id;
    private boolean isSynced;
    private Map<String, String> metadata;
    private String userId;

    public DbUser() {
        this(0, null, null, null, false, 31, null);
    }

    public static /* synthetic */ DbUser copy$default(DbUser dbUser, int i10, String str, String str2, Map map, boolean z5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dbUser.id;
        }
        if ((i11 & 2) != 0) {
            str = dbUser.userId;
        }
        if ((i11 & 4) != 0) {
            str2 = dbUser.endUserId;
        }
        if ((i11 & 8) != 0) {
            map = dbUser.metadata;
        }
        if ((i11 & 16) != 0) {
            z5 = dbUser.isSynced;
        }
        boolean z6 = z5;
        String str3 = str2;
        return dbUser.copy(i10, str, str3, map, z6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEndUserId() {
        return this.endUserId;
    }

    public final Map<String, String> component4() {
        return this.metadata;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsSynced() {
        return this.isSynced;
    }

    public final DbUser copy(int id2, String userId, String endUserId, Map<String, String> metadata, boolean isSynced) {
        Intrinsics.d(endUserId, "endUserId");
        Intrinsics.d(metadata, "metadata");
        return new DbUser(id2, userId, endUserId, metadata, isSynced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DbUser)) {
            return false;
        }
        DbUser dbUser = (DbUser) other;
        return this.id == dbUser.id && Intrinsics.areEqual(this.userId, dbUser.userId) && Intrinsics.areEqual(this.endUserId, dbUser.endUserId) && Intrinsics.areEqual(this.metadata, dbUser.metadata) && this.isSynced == dbUser.isSynced;
    }

    public final String getEndUserId() {
        return this.endUserId;
    }

    public final int getId() {
        return this.id;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.userId;
        int j10 = AbstractC3533l.j(C.e((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.endUserId), 31, this.metadata);
        boolean z5 = this.isSynced;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return j10 + i10;
    }

    public final boolean isSynced() {
        return this.isSynced;
    }

    public final void setEndUserId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.endUserId = str;
    }

    public final void setId(int i10) {
        this.id = i10;
    }

    public final void setMetadata(Map<String, String> map) {
        Intrinsics.d(map, "<set-?>");
        this.metadata = map;
    }

    public final void setSynced(boolean z5) {
        this.isSynced = z5;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DbUser(id=");
        sb2.append(this.id);
        sb2.append(", userId=");
        sb2.append(this.userId);
        sb2.append(", endUserId=");
        sb2.append(this.endUserId);
        sb2.append(", metadata=");
        sb2.append(this.metadata);
        sb2.append(", isSynced=");
        return AbstractC0032a.h(sb2, this.isSynced, ')');
    }

    public DbUser(int i10, String str, String endUserId, Map<String, String> metadata, boolean z5) {
        Intrinsics.d(endUserId, "endUserId");
        Intrinsics.d(metadata, "metadata");
        this.id = i10;
        this.userId = str;
        this.endUserId = endUserId;
        this.metadata = metadata;
        this.isSynced = z5;
    }

    public /* synthetic */ DbUser(int i10, String str, String str2, Map map, boolean z5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? new HashMap() : map, (i11 & 16) != 0 ? false : z5);
    }
}
