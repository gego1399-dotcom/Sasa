package kb;

import A.B;
import android.content.Context;

/* renamed from: kb.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4028c extends AbstractC4029d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f50639a;

    /* renamed from: b, reason: collision with root package name */
    public final tb.a f50640b;

    /* renamed from: c, reason: collision with root package name */
    public final tb.a f50641c;

    /* renamed from: d, reason: collision with root package name */
    public final String f50642d;

    public C4028c(Context context, tb.a aVar, tb.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f50639a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f50640b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f50641c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f50642d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4029d) {
            C4028c c4028c = (C4028c) ((AbstractC4029d) obj);
            if (this.f50639a.equals(c4028c.f50639a) && this.f50640b.equals(c4028c.f50640b) && this.f50641c.equals(c4028c.f50641c) && this.f50642d.equals(c4028c.f50642d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f50639a.hashCode() ^ 1000003) * 1000003) ^ this.f50640b.hashCode()) * 1000003) ^ this.f50641c.hashCode()) * 1000003) ^ this.f50642d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f50639a);
        sb2.append(", wallClock=");
        sb2.append(this.f50640b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f50641c);
        sb2.append(", backendName=");
        return B.q(sb2, this.f50642d, "}");
    }
}
