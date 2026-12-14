package Yh;

import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f18925a;

    /* renamed from: b, reason: collision with root package name */
    public d f18926b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f18927c;

    /* renamed from: d, reason: collision with root package name */
    public Map f18928d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f18925a.equals(eVar.f18925a) && this.f18926b.equals(eVar.f18926b) && Objects.equals(this.f18927c, eVar.f18927c) && this.f18928d.equals(eVar.f18928d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f18925a, this.f18926b, this.f18927c, this.f18928d);
    }
}
