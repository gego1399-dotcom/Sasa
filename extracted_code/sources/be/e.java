package be;

import java.util.Map;
import tc.C4874j;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4874j f23005a;

    @Override // be.l
    public final void a(Map map) {
        boolean equals = ((String) map.get("s")).equals("ok");
        C4874j c4874j = this.f23005a;
        if (equals) {
            c4874j.b(map.get("d"));
        } else {
            c4874j.a(new Exception((String) map.get("d")));
        }
    }
}
