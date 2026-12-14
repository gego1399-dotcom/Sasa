package Ug;

import Sh.p;
import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.PaymentData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import uc.AbstractC4918a;

/* loaded from: classes.dex */
public final class a implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f16232a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.plugin.common.a f16233b;

    public a(Activity activity) {
        this.f16232a = activity;
    }

    public static LinkedHashMap a(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.c(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                linkedHashMap.putAll(a((JSONObject) obj));
            } else {
                linkedHashMap.put(next, jSONObject.get(next).toString());
            }
        }
        return linkedHashMap;
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 991) {
            if (i11 != -1) {
                try {
                    if (i11 == 0) {
                        io.flutter.plugin.common.a aVar = this.f16233b;
                        if (aVar != null) {
                            aVar.error("paymentCanceled", "User canceled payment authorization", null);
                        }
                    } else if (i11 == 1) {
                        Status a2 = AbstractC4918a.a(intent);
                        if (a2 != null) {
                            int i12 = a2.f28743a;
                            io.flutter.plugin.common.a aVar2 = this.f16233b;
                            if (aVar2 != null) {
                                aVar2.error("transactionFailed", "statusCode: " + i12 + ", statusMessage: " + a2.f28744b + ", isSuccess: " + a2.f() + ", isCanceled: " + (i12 == 16) + ", isInterrupted: " + (i12 == 14), null);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } else if (intent != null) {
                PaymentData f6 = PaymentData.f(intent);
                if (f6 != null) {
                    LinkedHashMap a10 = a(new JSONObject(f6.R()));
                    try {
                        io.flutter.plugin.common.a aVar3 = this.f16233b;
                        if (aVar3 != null) {
                            aVar3.success(a10);
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused2) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    try {
                        io.flutter.plugin.common.a aVar4 = this.f16233b;
                        if (aVar4 != null) {
                            aVar4.error("8", "Unexpected empty result data.", null);
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } catch (Exception unused3) {
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
