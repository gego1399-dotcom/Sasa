package com.google.android.gms.tagmanager;

import A0.ComponentCallbacks2C0061e;
import Ac.d;
import Dc.f;
import G6.e;
import Ub.c;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.talabat.R;
import dc.AbstractC2931r0;
import dc.BinderC2920l0;
import dc.BinderC2924n0;
import dc.C2918k0;
import dc.DialogInterfaceOnClickListenerC2902c0;
import dc.RunnableC2926o0;
import java.util.concurrent.TimeUnit;
import sc.h;
import sc.n;
import sc.r;

/* loaded from: classes3.dex */
public class TagManagerApiImpl extends r {
    public TagManagerApiImpl() {
        super("com.google.android.gms.tagmanager.ITagManagerApi");
    }

    @Override // sc.q
    public void initialize(c cVar, n nVar, h hVar) throws RemoteException {
        C2918k0 a2 = C2918k0.a((Context) ObjectWrapper.unwrap(cVar), nVar);
        AbstractC2931r0.c(2);
        System.currentTimeMillis();
        synchronized (a2.f42152h) {
            if (a2.m) {
                return;
            }
            try {
                if (!C2918k0.c(a2.f42145a)) {
                    AbstractC2931r0.s("Tag Manager fails to initialize (TagManagerService not enabled in the manifest)");
                    return;
                }
                Pair b7 = a2.b();
                String str = (String) b7.first;
                String str2 = (String) b7.second;
                if (str == null || str2 == null) {
                    AbstractC2931r0.s("Tag Manager's event handler WILL NOT be installed (no container loaded)");
                } else {
                    if (str.length() != 0) {
                        "Loading container ".concat(str);
                    }
                    AbstractC2931r0.c(4);
                    a2.f42148d.execute(new d(a2, str, str2, 10));
                    a2.f42149e.schedule(new f(25, a2), 5000L, TimeUnit.MILLISECONDS);
                    if (!a2.n) {
                        AbstractC2931r0.c(4);
                        a2.n = true;
                        try {
                            a2.f42146b.Z(new BinderC2920l0(a2));
                        } catch (RemoteException e10) {
                            AbstractC2931r0.p("Error communicating with measurement proxy: ", e10, a2.f42145a);
                        }
                        try {
                            a2.f42146b.B0(new BinderC2924n0(a2));
                        } catch (RemoteException e11) {
                            AbstractC2931r0.p("Error communicating with measurement proxy: ", e11, a2.f42145a);
                        }
                        a2.f42145a.registerComponentCallbacks(new ComponentCallbacks2C0061e(1, a2));
                        AbstractC2931r0.c(4);
                    }
                }
                System.currentTimeMillis();
                AbstractC2931r0.c(4);
            } finally {
                a2.m = true;
            }
        }
    }

    @Override // sc.q
    @Deprecated
    public void preview(Intent intent, c cVar) {
        AbstractC2931r0.s("Deprecated. Please use previewIntent instead.");
    }

    @Override // sc.q
    public void previewIntent(Intent intent, c cVar, c cVar2, n nVar, h hVar) {
        Context context = (Context) ObjectWrapper.unwrap(cVar);
        Context context2 = (Context) ObjectWrapper.unwrap(cVar2);
        C2918k0 a2 = C2918k0.a(context, nVar);
        e eVar = new e(intent, context, context2, a2);
        try {
            a2.f42148d.execute(new RunnableC2926o0(0, a2, intent.getData()));
            String string = context2.getResources().getString(R.string.tagmanager_preview_dialog_title);
            String string2 = context2.getResources().getString(R.string.tagmanager_preview_dialog_message);
            String string3 = context2.getResources().getString(R.string.tagmanager_preview_dialog_button);
            AlertDialog create = new AlertDialog.Builder(context).create();
            create.setTitle(string);
            create.setMessage(string2);
            create.setButton(-1, string3, new DialogInterfaceOnClickListenerC2902c0(eVar));
            create.show();
        } catch (Exception e10) {
            String valueOf = String.valueOf(e10.getMessage());
            AbstractC2931r0.t(valueOf.length() != 0 ? "Calling preview threw an exception: ".concat(valueOf) : new String("Calling preview threw an exception: "));
        }
    }
}
