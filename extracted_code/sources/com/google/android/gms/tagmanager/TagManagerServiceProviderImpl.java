package com.google.android.gms.tagmanager;

import Ub.c;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import dc.BinderC2928p0;
import dc.W;
import sc.h;
import sc.n;
import sc.u;

/* loaded from: classes3.dex */
public class TagManagerServiceProviderImpl extends u {

    /* renamed from: a, reason: collision with root package name */
    public static volatile BinderC2928p0 f30926a;

    public TagManagerServiceProviderImpl() {
        super("com.google.android.gms.tagmanager.ITagManagerServiceProvider");
    }

    @Override // sc.t
    public W getService(c cVar, n nVar, h hVar) throws RemoteException {
        BinderC2928p0 binderC2928p0;
        BinderC2928p0 binderC2928p02 = f30926a;
        if (binderC2928p02 != null) {
            return binderC2928p02;
        }
        synchronized (TagManagerServiceProviderImpl.class) {
            try {
                binderC2928p0 = f30926a;
                if (binderC2928p0 == null) {
                    binderC2928p0 = new BinderC2928p0((Context) ObjectWrapper.unwrap(cVar), nVar, hVar);
                    f30926a = binderC2928p0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return binderC2928p0;
    }
}
