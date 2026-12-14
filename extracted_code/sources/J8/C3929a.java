package j8;

import Ig.E;
import Ig.r;
import Ig.y;
import com.checkout.components.core.network.model.request.Risk;
import com.checkout.components.core.network.model.request.SessionMetaData;
import java.util.Map;
import k8.C4024a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3929a extends r {
    public final /* synthetic */ r n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f49947o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f49948p;

    public C3929a(r rVar, r rVar2, r rVar3) {
        this.n = rVar;
        this.f49947o = rVar2;
        this.f49948p = rVar3;
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        throw new UnsupportedOperationException("Deserialization of Apm requests is not supported");
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        C4024a c4024a = (C4024a) obj;
        Intrinsics.d(writer, "writer");
        if (c4024a == null) {
            writer.h();
            return;
        }
        writer.b();
        writer.g("type").p(c4024a.f50545b);
        SessionMetaData sessionMetaData = c4024a.f50547d;
        writer.g("session_metadata");
        this.f49947o.toJson(writer, sessionMetaData);
        Risk risk = c4024a.f50548e;
        if (risk != null) {
            writer.g("risk");
            this.f49948p.toJson(writer, risk);
        }
        for (Map.Entry entry : c4024a.f50546c.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            writer.g(str);
            this.n.toJson(writer, value);
        }
        writer.e();
    }
}
