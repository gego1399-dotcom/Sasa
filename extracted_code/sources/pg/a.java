package Pg;

import I2.C0484b;
import Oh.b;
import Qg.c;
import Qg.i;
import Sh.f;
import Sh.j;
import android.content.Context;
import dl.J;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LPg/a;", "LOh/b;", "<init>", "()V", "card_tokenization_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f12452a;

    /* renamed from: b, reason: collision with root package name */
    public j f12453b;

    /* renamed from: c, reason: collision with root package name */
    public i f12454c;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        i iVar = new i(context);
        this.f12454c = iVar;
        f fVar = flutterPluginBinding.f47278c;
        MethodChannel methodChannel = new MethodChannel(fVar, "card_tokenization/flow");
        this.f12452a = methodChannel;
        methodChannel.b(iVar);
        j jVar = new j(fVar, "card_tokenization/flow/events");
        this.f12453b = jVar;
        jVar.a(iVar);
        ((C0484b) flutterPluginBinding.f47280e).d("card_tokenization/flow_card_entry_view", new c(iVar));
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f12452a;
        if (methodChannel != null) {
            if (methodChannel == null) {
                Intrinsics.k("flowChannel");
                throw null;
            }
            methodChannel.b(null);
        }
        j jVar = this.f12453b;
        if (jVar != null) {
            if (jVar == null) {
                Intrinsics.k("flowEventChannel");
                throw null;
            }
            jVar.a(null);
        }
        i iVar = this.f12454c;
        if (iVar != null) {
            iVar.d();
            iVar.f12937c = null;
            J.h(iVar.f12936b, null);
        }
        this.f12454c = null;
    }
}
