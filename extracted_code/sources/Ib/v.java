package Ib;

import android.content.ComponentName;
import android.os.UserHandle;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f7785a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7786b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f7787c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7788d;

    /* renamed from: e, reason: collision with root package name */
    public final UserHandle f7789e;

    public v(ComponentName componentName) {
        this.f7785a = null;
        this.f7786b = null;
        Preconditions.checkNotNull(componentName);
        this.f7787c = componentName;
        this.f7788d = false;
        this.f7789e = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Objects.equal(this.f7785a, vVar.f7785a) && Objects.equal(this.f7786b, vVar.f7786b) && Objects.equal(this.f7787c, vVar.f7787c) && this.f7788d == vVar.f7788d && Objects.equal(this.f7789e, vVar.f7789e);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f7785a, this.f7786b, this.f7787c, 4225, Boolean.valueOf(this.f7788d), this.f7789e);
    }

    public final String toString() {
        String str = this.f7785a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f7787c;
        Preconditions.checkNotNull(componentName);
        return componentName.flattenToString();
    }

    public v(String str) {
        this(str, "com.google.android.gms", false, null);
    }

    public v(String str, String str2, boolean z5, UserHandle userHandle) {
        Preconditions.checkNotEmpty(str);
        this.f7785a = str;
        Preconditions.checkNotEmpty(str2);
        this.f7786b = str2;
        this.f7787c = null;
        this.f7788d = z5;
        this.f7789e = userHandle;
    }
}
