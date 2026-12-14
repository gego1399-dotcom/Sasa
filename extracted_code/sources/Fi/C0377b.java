package Fi;

import f.C3227c;
import f.C3231g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import r2.C4690d;

/* renamed from: Fi.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C0377b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5213c;

    public /* synthetic */ C0377b(boolean z5, int i10, Object obj) {
        this.f5211a = i10;
        this.f5213c = obj;
        this.f5212b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5211a) {
            case 0:
                StringBuilder sb2 = (StringBuilder) this.f5213c;
                Byte b7 = (Byte) obj;
                byte byteValue = b7.byteValue();
                if (AbstractC0378c.f5214a.contains(b7) || AbstractC0378c.f5218e.contains(b7)) {
                    sb2.append((char) byteValue);
                } else if (this.f5212b && byteValue == 32) {
                    sb2.append('+');
                } else {
                    sb2.append(AbstractC0378c.h(byteValue));
                }
                return Unit.INSTANCE;
            default:
                C3227c c3227c = (C3227c) this.f5213c;
                c3227c.e(this.f5212b);
                return new C3231g((C4690d) obj, c3227c);
        }
    }
}
