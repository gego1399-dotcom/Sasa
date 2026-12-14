package P2;

import A.B;
import Rh.C;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class s implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final String f12192a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12193b;

    /* renamed from: c, reason: collision with root package name */
    public final List f12194c;

    public s(String str, String str2, List list) {
        this.f12192a = str;
        this.f12193b = str2;
        this.f12194c = Collections.unmodifiableList(new ArrayList(list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s.class == obj.getClass()) {
            s sVar = (s) obj;
            if (TextUtils.equals(this.f12192a, sVar.f12192a) && TextUtils.equals(this.f12193b, sVar.f12193b) && this.f12194c.equals(sVar.f12194c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f12192a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f12193b;
        return this.f12194c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f12192a;
        sb2.append(str != null ? B.q(C.v(" [", str, ", "), this.f12193b, "]") : "");
        return sb2.toString();
    }
}
