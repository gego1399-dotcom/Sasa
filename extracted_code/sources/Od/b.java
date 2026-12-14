package Od;

import Rd.B;
import Rd.U0;
import java.io.File;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final B f11292a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11293b;

    /* renamed from: c, reason: collision with root package name */
    public final File f11294c;

    public b(B b7, String str, File file) {
        this.f11292a = b7;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f11293b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f11294c = file;
    }

    public static b a(B b7, String str, File file) {
        return new b(b7, str, file);
    }

    public final U0 b() {
        return this.f11292a;
    }

    public final File c() {
        return this.f11294c;
    }

    public final String d() {
        return this.f11293b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11292a.equals(bVar.f11292a) && this.f11293b.equals(bVar.f11293b) && this.f11294c.equals(bVar.f11294c);
    }

    public final int hashCode() {
        return ((((this.f11292a.hashCode() ^ 1000003) * 1000003) ^ this.f11293b.hashCode()) * 1000003) ^ this.f11294c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f11292a + ", sessionId=" + this.f11293b + ", reportFile=" + this.f11294c + "}";
    }
}
