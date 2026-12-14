package Va;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final AccessToken f16980a;

    /* renamed from: b, reason: collision with root package name */
    public final AuthenticationToken f16981b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f16982c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f16983d;

    public q(AccessToken accessToken, AuthenticationToken authenticationToken, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        this.f16980a = accessToken;
        this.f16981b = authenticationToken;
        this.f16982c = linkedHashSet;
        this.f16983d = linkedHashSet2;
    }

    public final AccessToken a() {
        return this.f16980a;
    }

    public final Set b() {
        return this.f16982c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.f16980a, qVar.f16980a) && Intrinsics.areEqual(this.f16981b, qVar.f16981b) && Intrinsics.areEqual(this.f16982c, qVar.f16982c) && Intrinsics.areEqual(this.f16983d, qVar.f16983d);
    }

    public final int hashCode() {
        int hashCode = this.f16980a.hashCode() * 31;
        AuthenticationToken authenticationToken = this.f16981b;
        return this.f16983d.hashCode() + ((this.f16982c.hashCode() + ((hashCode + (authenticationToken == null ? 0 : authenticationToken.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "LoginResult(accessToken=" + this.f16980a + ", authenticationToken=" + this.f16981b + ", recentlyGrantedPermissions=" + this.f16982c + ", recentlyDeniedPermissions=" + this.f16983d + ')';
    }
}
