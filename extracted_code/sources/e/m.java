package e;

import E1.AbstractC0262b;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;
import i.AbstractC3621h;
import j.C3899a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m extends AbstractC3621h {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f43084h;

    public m(n nVar) {
        this.f43084h = nVar;
    }

    @Override // i.AbstractC3621h
    public final void b(int i10, j.b contract, Object obj) {
        Bundle bundle;
        int i11;
        Intrinsics.d(contract, "contract");
        n nVar = this.f43084h;
        C3899a synchronousResult = contract.getSynchronousResult(nVar, obj);
        if (synchronousResult != null) {
            new Handler(Looper.getMainLooper()).post(new l(this, i10, synchronousResult, 0));
            return;
        }
        Intent createIntent = contract.createIntent(nVar, obj);
        if (createIntent.getExtras() != null) {
            Bundle extras = createIntent.getExtras();
            Intrinsics.checkNotNull(extras);
            if (extras.getClassLoader() == null) {
                createIntent.setExtrasClassLoader(nVar.getClassLoader());
            }
        }
        if (createIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = createIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            createIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if (Intrinsics.areEqual("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", createIntent.getAction())) {
            String[] stringArrayExtra = createIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0262b.k(nVar, stringArrayExtra, i10);
            return;
        }
        if (!Intrinsics.areEqual("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", createIntent.getAction())) {
            nVar.startActivityForResult(createIntent, i10, bundle2);
            return;
        }
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) createIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            Intrinsics.checkNotNull(intentSenderRequest);
            i11 = i10;
            try {
                nVar.startIntentSenderForResult(intentSenderRequest.getF20208a(), i11, intentSenderRequest.getF20209b(), intentSenderRequest.getF20210c(), intentSenderRequest.getF20211d(), 0, bundle2);
                Unit unit = Unit.INSTANCE;
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                new Handler(Looper.getMainLooper()).post(new l(this, i11, e, 1));
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
            i11 = i10;
        }
    }
}
