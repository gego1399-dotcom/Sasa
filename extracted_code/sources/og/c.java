package Og;

import A.B;
import B9.g;
import Sh.p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LOg/c;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "LSh/p;", "<init>", "()V", "benefit_pay_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class c implements Oh.b, io.flutter.plugin.common.d, Ph.a, p {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f11439a;

    /* renamed from: b, reason: collision with root package name */
    public Context f11440b;

    /* renamed from: c, reason: collision with root package name */
    public ActivityPluginBinding f11441c;

    /* renamed from: d, reason: collision with root package name */
    public Activity f11442d;

    /* renamed from: e, reason: collision with root package name */
    public io.flutter.plugin.common.a f11443e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f11444f = new ArrayList();

    public final ArrayList a() {
        int collectionSizeOrDefault;
        ArrayList arrayList = this.f11444f;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String name = ((d) it.next()).name();
            Locale locale = Locale.getDefault();
            Intrinsics.c(locale, "getDefault(...)");
            String lowerCase = name.toLowerCase(locale);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        return arrayList2;
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        if (this.f11443e == null || i10 != 238) {
            return false;
        }
        if (i11 == -1) {
            if ((intent != null ? intent.getAction() : null) != null) {
                g.f(intent);
                return true;
            }
        }
        ArrayList arrayList = this.f11444f;
        if (i11 == 0) {
            arrayList.add(d.f11449e);
            io.flutter.plugin.common.a aVar = this.f11443e;
            if (aVar != null) {
                aVar.error("closeByUserInteraction", "Closed by user interaction", a());
                return false;
            }
            Intrinsics.k("result");
            throw null;
        }
        arrayList.add(d.f11450f);
        io.flutter.plugin.common.a aVar2 = this.f11443e;
        if (aVar2 != null) {
            aVar2.error("benefitPayException", "Failed to complete payment", a());
            return false;
        }
        Intrinsics.k("result");
        throw null;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f11441c = binding;
        Activity activity = binding.getActivity();
        Intrinsics.c(activity, "getActivity(...)");
        this.f11442d = activity;
        binding.d(this);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f11440b = context;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "benefit_pay");
        this.f11439a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f11441c;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(this);
        }
        this.f11441c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f11439a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        ArrayList arrayList = this.f11444f;
        arrayList.clear();
        String str = call.f47337a;
        if (!Intrinsics.areEqual(str, "initiatePayment")) {
            if (!Intrinsics.areEqual(str, "isUserHaveBenefitPayApp")) {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            }
            Context context = this.f11440b;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            boolean z5 = false;
            try {
                context.getPackageManager().getPackageInfo("mobi.foo.benefit", 0);
                z5 = true;
            } catch (Exception unused) {
            }
            ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(z5));
            return;
        }
        Object obj = call.f47338b;
        HashMap hashMap = obj instanceof HashMap ? (HashMap) obj : null;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
        this.f11443e = aVar;
        if (hashMap == null) {
            aVar.error("invalidArgument", "Expected a HashMap", a());
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Object obj2 = hashMap.get("paymentId");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            arrayList2.add("paymentId");
        }
        Object obj3 = hashMap.get("appId");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 == null) {
            arrayList2.add("appId");
        }
        Object obj4 = hashMap.get("merchantId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        if (str4 == null) {
            arrayList2.add("merchantId");
        }
        Object obj5 = hashMap.get("secretKey");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str5 == null) {
            arrayList2.add("secretKey");
        }
        Object obj6 = hashMap.get("amount");
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (str6 == null) {
            arrayList2.add("amount");
        }
        Object obj7 = hashMap.get("countryCode");
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (str7 == null) {
            arrayList2.add("countryCode");
        }
        Object obj8 = hashMap.get("currencyCode");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        if (str8 == null) {
            arrayList2.add("currencyCode");
        }
        Object obj9 = hashMap.get("merchantCategoryCode");
        String str9 = obj9 instanceof String ? (String) obj9 : null;
        if (str9 == null) {
            arrayList2.add("merchantCategoryCode");
        }
        Object obj10 = hashMap.get("merchantName");
        String str10 = str9;
        String str11 = obj10 instanceof String ? (String) obj10 : null;
        if (str11 == null) {
            arrayList2.add("merchantName");
        }
        Object obj11 = hashMap.get("merchantCity");
        String str12 = obj11 instanceof String ? (String) obj11 : null;
        if (str12 == null) {
            arrayList2.add("merchantCity");
        }
        if (!arrayList2.isEmpty()) {
            aVar.error("invalidArgument", B.m("Issues found: ", CollectionsKt.T(arrayList2, ", ", null, null, null, 62), " are missing"), a());
            return;
        }
        arrayList.add(d.f11445a);
        try {
            Context context2 = this.f11440b;
            if (context2 == null) {
                Intrinsics.k("context");
                throw null;
            }
            Dl.b bVar = new Dl.b(context2);
            String str13 = str4;
            bVar.setListener(new b(this, str3, str2, str13, str5, str6, str7, str8, str10, str11, str12, (io.flutter.plugin.common.a) result));
            bVar.performClick();
        } catch (Exception e10) {
            arrayList.add(d.f11448d);
            aVar.error("benefitPayException", e10.getMessage(), a());
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f11441c = binding;
        binding.d(this);
    }
}
