package uc;

import Fb.i;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.PaymentData;

/* loaded from: classes3.dex */
public final class g extends Fragment {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f55469d = 0;

    /* renamed from: a, reason: collision with root package name */
    public int f55470a;

    /* renamed from: b, reason: collision with root package name */
    public f f55471b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f55472c;

    public final void a(Task task) {
        if (this.f55472c) {
            return;
        }
        int i10 = 1;
        this.f55472c = true;
        Activity activity = getActivity();
        activity.getFragmentManager().beginTransaction().remove(this).commit();
        if (task == null) {
            AbstractC4918a.c(activity, this.f55470a, 0, new Intent());
            return;
        }
        int i11 = this.f55470a;
        int i12 = AbstractC4918a.f55459c;
        if (activity.isFinishing()) {
            Log.isLoggable("AutoResolveHelper", 3);
            return;
        }
        Exception i13 = task.i();
        if (i13 instanceof i) {
            try {
                ((i) i13).f5104a.R(activity, i11);
                return;
            } catch (IntentSender.SendIntentException e10) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Error starting pending intent!", e10);
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent();
        if (task.m()) {
            PaymentData paymentData = (PaymentData) task.j();
            paymentData.getClass();
            SafeParcelableSerializer.serializeToIntentExtra(paymentData, intent, "com.google.android.gms.wallet.PaymentData");
            i10 = -1;
        } else if (i13 instanceof Fb.c) {
            Fb.c cVar = (Fb.c) i13;
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(cVar.f5104a.f28743a, cVar.getMessage(), null, null));
        } else {
            if (Log.isLoggable("AutoResolveHelper", 6)) {
                Log.e("AutoResolveHelper", "Unexpected non API exception!", i13);
            }
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(8, "Unexpected non API exception when trying to deliver the task result to an activity!", null, null));
        }
        AbstractC4918a.c(activity, i11, i10, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f55470a = getArguments().getInt("requestCode");
        if (AbstractC4918a.f55458b != getArguments().getLong("initializationElapsedRealtime")) {
            this.f55471b = null;
        } else {
            this.f55471b = (f) f.f55464e.get(getArguments().getInt("resolveCallId"));
        }
        boolean z5 = false;
        if (bundle != null && bundle.getBoolean("delivered")) {
            z5 = true;
        }
        this.f55472c = z5;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        f fVar = this.f55471b;
        if (fVar == null || fVar.f55467b != this) {
            return;
        }
        fVar.f55467b = null;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        f fVar = this.f55471b;
        if (fVar != null) {
            fVar.f55467b = this;
            fVar.a();
        } else {
            if (Log.isLoggable("AutoResolveHelper", 5)) {
                Log.w("AutoResolveHelper", "Sending canceled result for garbage collected task!");
            }
            a(null);
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("delivered", this.f55472c);
        f fVar = this.f55471b;
        if (fVar == null || fVar.f55467b != this) {
            return;
        }
        fVar.f55467b = null;
    }
}
