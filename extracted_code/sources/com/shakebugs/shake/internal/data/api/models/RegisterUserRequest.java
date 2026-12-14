package com.shakebugs.shake.internal.data.api.models;

import Ne.a;
import Ne.c;
import Rh.C;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.internal.q3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR,\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/shakebugs/shake/internal/data/api/models/RegisterUserRequest;", "", "endUserId", "", "metadata", "", "token", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getEndUserId", "()Ljava/lang/String;", "setEndUserId", "(Ljava/lang/String;)V", "getMetadata", "()Ljava/util/Map;", "setMetadata", "(Ljava/util/Map;)V", "getToken", "setToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RegisterUserRequest {

    @a
    @c("end_user_id")
    private String endUserId;

    @a
    @c("metadata_")
    @q3
    private Map<String, String> metadata;

    @a
    @c(RemoteMessageConst.DEVICE_TOKEN)
    private String token;

    public RegisterUserRequest() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterUserRequest copy$default(RegisterUserRequest registerUserRequest, String str, Map map, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = registerUserRequest.endUserId;
        }
        if ((i10 & 2) != 0) {
            map = registerUserRequest.metadata;
        }
        if ((i10 & 4) != 0) {
            str2 = registerUserRequest.token;
        }
        return registerUserRequest.copy(str, map, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEndUserId() {
        return this.endUserId;
    }

    public final Map<String, String> component2() {
        return this.metadata;
    }

    /* renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final RegisterUserRequest copy(String endUserId, Map<String, String> metadata, String token) {
        return new RegisterUserRequest(endUserId, metadata, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterUserRequest)) {
            return false;
        }
        RegisterUserRequest registerUserRequest = (RegisterUserRequest) other;
        return Intrinsics.areEqual(this.endUserId, registerUserRequest.endUserId) && Intrinsics.areEqual(this.metadata, registerUserRequest.metadata) && Intrinsics.areEqual(this.token, registerUserRequest.token);
    }

    public final String getEndUserId() {
        return this.endUserId;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.endUserId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.metadata;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.token;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEndUserId(String str) {
        this.endUserId = str;
    }

    public final void setMetadata(Map<String, String> map) {
        this.metadata = map;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RegisterUserRequest(endUserId=");
        sb2.append(this.endUserId);
        sb2.append(", metadata=");
        sb2.append(this.metadata);
        sb2.append(", token=");
        return C.s(sb2, this.token, ')');
    }

    public RegisterUserRequest(String str, Map<String, String> map, String str2) {
        this.endUserId = str;
        this.metadata = map;
        this.token = str2;
    }

    public /* synthetic */ RegisterUserRequest(String str, Map map, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : str2);
    }
}
