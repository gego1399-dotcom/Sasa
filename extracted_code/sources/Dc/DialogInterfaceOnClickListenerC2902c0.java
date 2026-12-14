package dc;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* renamed from: dc.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnClickListenerC2902c0 implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6.e f42063a;

    public DialogInterfaceOnClickListenerC2902c0(G6.e eVar) {
        this.f42063a = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Context context = this.f42063a.f5566b;
        String packageName = context.getPackageName();
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage == null) {
            String valueOf = String.valueOf(packageName);
            AbstractC2931r0.s(valueOf.length() != 0 ? "No launch activity found for package name: ".concat(valueOf) : new String("No launch activity found for package name: "));
            return;
        }
        String valueOf2 = String.valueOf(packageName);
        if (valueOf2.length() != 0) {
            "Invoke the launch activity for package name: ".concat(valueOf2);
        }
        AbstractC2931r0.c(4);
        context.startActivity(launchIntentForPackage);
    }
}
