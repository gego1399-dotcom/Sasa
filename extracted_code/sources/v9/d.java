package V9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final L8.a f16914a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f16915b;

    public d(L8.a textLabelMapper, L8.a inputFieldStateMapper) {
        Intrinsics.d(textLabelMapper, "textLabelMapper");
        Intrinsics.d(inputFieldStateMapper, "inputFieldStateMapper");
        this.f16914a = textLabelMapper;
        this.f16915b = inputFieldStateMapper;
    }

    @Override // L8.a
    public final Object a(Object obj) {
        Z9.d from = (Z9.d) obj;
        Intrinsics.d(from, "from");
        Y9.b bVar = (Y9.b) this.f16915b.a(from.f19193a);
        Y9.a aVar = new Y9.a(bVar, (Y9.d) this.f16914a.a(from.f19194b));
        Integer num = from.f19195c;
        if (num != null) {
            bVar.f18690b.setValue(Integer.valueOf(num.intValue()));
        }
        return aVar;
    }
}
