package Ig;

import java.util.Map;
import k8.C4025b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Ig.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0530p extends r {
    public final /* synthetic */ int n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f8056o;

    public /* synthetic */ C0530p(r rVar, int i10) {
        this.n = i10;
        this.f8056o = rVar;
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        switch (this.n) {
            case 0:
                return this.f8056o.fromJson(reader);
            case 1:
                boolean z5 = reader.f8074e;
                reader.f8074e = true;
                try {
                    return this.f8056o.fromJson(reader);
                } finally {
                    reader.f8074e = z5;
                }
            case 2:
                boolean z6 = reader.f8075f;
                reader.f8075f = true;
                try {
                    return this.f8056o.fromJson(reader);
                } finally {
                    reader.f8075f = z6;
                }
            default:
                Intrinsics.d(reader, "reader");
                throw new UnsupportedOperationException("Deserialization of payment-context requests is not supported");
        }
    }

    @Override // Ig.r
    public boolean isLenient() {
        switch (this.n) {
            case 0:
                return this.f8056o.isLenient();
            case 1:
                return true;
            case 2:
                return this.f8056o.isLenient();
            default:
                return super.isLenient();
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        switch (this.n) {
            case 0:
                boolean z5 = writer.f7957g;
                writer.f7957g = true;
                try {
                    this.f8056o.toJson(writer, obj);
                    return;
                } finally {
                    writer.f7957g = z5;
                }
            case 1:
                boolean z6 = writer.f7956f;
                writer.f7956f = true;
                try {
                    this.f8056o.toJson(writer, obj);
                    return;
                } finally {
                    writer.f7956f = z6;
                }
            case 2:
                this.f8056o.toJson(writer, obj);
                return;
            default:
                C4025b c4025b = (C4025b) obj;
                Intrinsics.d(writer, "writer");
                if (c4025b == null) {
                    writer.h();
                    return;
                }
                writer.b();
                writer.g("type").p(c4025b.f50549a);
                for (Map.Entry entry : c4025b.f50550b.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    writer.g(str);
                    this.f8056o.toJson(writer, value);
                }
                writer.e();
                return;
        }
    }

    public String toString() {
        switch (this.n) {
            case 0:
                return this.f8056o + ".serializeNulls()";
            case 1:
                return this.f8056o + ".lenient()";
            case 2:
                return this.f8056o + ".failOnUnknown()";
            default:
                return super.toString();
        }
    }
}
