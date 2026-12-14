package H1;

import android.content.res.Resources;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f6073a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f6074b;

    public i(Resources resources, Resources.Theme theme) {
        this.f6073a = resources;
        this.f6074b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f6073a.equals(iVar.f6073a) && Objects.equals(this.f6074b, iVar.f6074b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f6073a, this.f6074b);
    }
}
