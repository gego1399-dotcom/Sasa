package X3;

import V3.C0979i;
import V3.W;
import android.content.Context;
import com.google.android.gms.wallet.button.ButtonOptions;
import ff.EnumC3307a;
import ff.EnumC3308b;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import o2.C4479d;
import vc.ViewOnClickListenerC5050a;

/* loaded from: classes3.dex */
public final class h extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18261c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f18264f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f18265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(EnumC3307a enumC3307a, EnumC3308b enumC3308b, int i10, String str) {
        super(1);
        this.f18264f = enumC3307a;
        this.f18265g = enumC3308b;
        this.f18262d = i10;
        this.f18263e = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18261c) {
            case 0:
                C0979i navArgument = (C0979i) obj;
                Intrinsics.d(navArgument, "$this$navArgument");
                N1.b bVar = navArgument.f16663a;
                KSerializer kSerializer = (KSerializer) this.f18264f;
                SerialDescriptor descriptor = kSerializer.getDescriptor();
                int i10 = this.f18262d;
                SerialDescriptor g8 = descriptor.g(i10);
                boolean b7 = g8.b();
                Map map = (Map) this.f18265g;
                W a2 = d.a(g8, map);
                if (a2 == null) {
                    throw new IllegalArgumentException(d.h(this.f18263e, g8.h(), kSerializer.getDescriptor().h(), map.toString()));
                }
                bVar.f10485c = a2;
                bVar.f10483a = b7;
                if (kSerializer.getDescriptor().i(i10)) {
                    bVar.f10484b = true;
                }
                return Unit.INSTANCE;
            default:
                Context context = (Context) obj;
                Intrinsics.d(context, "context");
                ViewOnClickListenerC5050a viewOnClickListenerC5050a = new ViewOnClickListenerC5050a(context);
                EnumC3307a enumC3307a = (EnumC3307a) this.f18264f;
                EnumC3308b enumC3308b = (EnumC3308b) this.f18265g;
                C4479d f6 = ButtonOptions.f();
                int i11 = enumC3307a.f44697a;
                ButtonOptions buttonOptions = (ButtonOptions) f6.f53358b;
                buttonOptions.f31020b = i11;
                buttonOptions.f31019a = enumC3308b.f44707a;
                buttonOptions.f31021c = this.f18262d;
                buttonOptions.f31023e = true;
                buttonOptions.f31022d = this.f18263e;
                viewOnClickListenerC5050a.a(buttonOptions);
                return viewOnClickListenerC5050a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(KSerializer kSerializer, int i10, Map map, String str) {
        super(1);
        this.f18264f = kSerializer;
        this.f18262d = i10;
        this.f18265g = map;
        this.f18263e = str;
    }
}
