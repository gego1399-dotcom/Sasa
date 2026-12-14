package androidx.fragment.app;

import Ak.C0111h;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import j.C3899a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1301e0 extends j.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21494a;

    public /* synthetic */ C1301e0(int i10) {
        this.f21494a = i10;
    }

    @Override // j.b
    public final Intent createIntent(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f21494a) {
            case 0:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent f20209b = intentSenderRequest.getF20209b();
                if (f20209b != null && (bundleExtra = f20209b.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    f20209b.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (f20209b.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        C0111h c0111h = new C0111h(intentSenderRequest.getF20208a());
                        c0111h.y(null);
                        c0111h.z(intentSenderRequest.getF20211d(), intentSenderRequest.getF20210c());
                        intentSenderRequest = c0111h.a();
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                if (k0.L(2)) {
                    intent.toString();
                }
                return intent;
            case 1:
                String[] input = (String[]) obj;
                Intrinsics.d(input, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                Intrinsics.c(putExtra, "putExtra(...)");
                return putExtra;
            default:
                Intent input2 = (Intent) obj;
                Intrinsics.d(input2, "input");
                return input2;
        }
    }

    @Override // j.b
    public C3899a getSynchronousResult(Context context, Object obj) {
        switch (this.f21494a) {
            case 1:
                String[] input = (String[]) obj;
                Intrinsics.d(context, "context");
                Intrinsics.d(input, "input");
                if (input.length == 0) {
                    return new C3899a(kotlin.collections.t.f50853a);
                }
                for (String str : input) {
                    if (F1.b.c(context, str) != 0) {
                        return null;
                    }
                }
                int l10 = kotlin.collections.z.l(input.length);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                for (String str2 : input) {
                    Pair pair = new Pair(str2, Boolean.TRUE);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return new C3899a(linkedHashMap);
            default:
                return super.getSynchronousResult(context, obj);
        }
    }

    @Override // j.b
    public final Object parseResult(int i10, Intent intent) {
        switch (this.f21494a) {
            case 0:
                return new ActivityResult(i10, intent);
            case 1:
                if (i10 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i11 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i11 == 0));
                        }
                        return kotlin.collections.y.x(CollectionsKt.O0(ArraysKt.filterNotNull(stringArrayExtra), arrayList));
                    }
                }
                return kotlin.collections.t.f50853a;
            default:
                return new ActivityResult(i10, intent);
        }
    }
}
