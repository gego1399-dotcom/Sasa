package L4;

import B9.q;
import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import vi.C5066c;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Q1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9703b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9704c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f9702a = i10;
        this.f9703b = obj;
        this.f9704c = obj2;
    }

    @Override // Q1.a
    public final void accept(Object obj) {
        switch (this.f9702a) {
            case 0:
                k this$0 = (k) this.f9703b;
                Activity activity = (Activity) this.f9704c;
                Intrinsics.d(this$0, "this$0");
                Intrinsics.d(activity, "$activity");
                C5066c c5066c = this$0.f9712e;
                if (c5066c != null) {
                    c5066c.D(activity, this$0.a(activity));
                    break;
                }
                break;
            default:
                q qVar = (q) this.f9703b;
                String str = (String) this.f9704c;
                qVar.getClass();
                qVar.f(String.format("(function(injectionId) {  var scopedProps = new Proxy(this.omidVerificationProperties || {}, {    get: function(target, prop) {      return prop === 'injectionId' ? injectionId : Reflect.get(target, prop);    }  });  var scopedGlobal = new Proxy(this, {    get: function(target, prop) {      return prop === 'omidVerificationProperties' ? scopedProps : Reflect.get(target, prop);    }  });  return (function(globalThis, omidVerificationProperties) {    %1$s  }).call(scopedGlobal, scopedGlobal, scopedProps);}).call(this, %2$s);", (String) obj, JSONObject.quote(str)));
                break;
        }
    }
}
