package com.incognia.internal;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.io.FilesKt;
import org.json.JSONObject;
import xj.C5226j;

/* loaded from: classes.dex */
public final class Cc {

    /* renamed from: f9, reason: collision with root package name */
    public static final List f35249f9 = CollectionsKt.listOf((String) wGk.l4b.getValue(), (String) wGk.SM6.getValue(), (String) wGk.m6.getValue(), (String) wGk.PCv.getValue(), (String) wGk.f38408C1.getValue(), (String) wGk.KVb.getValue(), (String) wGk.V9r.getValue(), (String) wGk.YX.getValue());
    public static final String sVU = (String) wGk.f38520jm.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final FW f35250W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f35251b;

    public Cc(S0A s0a, FW fw) {
        this.f35251b = s0a;
        this.f35250W = fw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Set b() {
        kotlin.collections.u uVar;
        LinkedHashSet J02;
        C5226j c5226j;
        String str;
        Context context;
        boolean optBoolean = ((JSONObject) this.f35251b.f36368b.get()).optBoolean((String) wGk.roT.getValue(), true);
        kotlin.collections.u uVar2 = kotlin.collections.u.f50854a;
        if (!optBoolean) {
            return uVar2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            S0A s0a = this.f35251b;
            String str2 = (String) wGk.Ez.getValue();
            List list = f35249f9;
            J02 = CollectionsKt.J0(s0a.b(str2, list));
            if (((JSONObject) this.f35251b.f36368b.get()).optBoolean((String) wGk.cPl.getValue(), false)) {
                J02.addAll(list);
            }
            c5226j = new C5226j();
            try {
                context = OQ.f36095b;
            } catch (Throwable unused) {
                str = null;
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            uVar = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        String packageName = context.getPackageName();
        this.f35250W.getClass();
        str = ((Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data") + '/' + packageName) + sVU;
        if (str != null) {
            c5226j.add(new File(str, (String) wGk.IH4.getValue()).getAbsolutePath());
            Iterator it = J02.iterator();
            while (it.hasNext()) {
                c5226j.add(new File(str, ((String) wGk.IH4.getValue()) + File.separator + ((String) it.next())).getAbsolutePath());
            }
        }
        File e02 = FilesKt.e0(Environment.getExternalStorageDirectory(), (String) wGk.lE.getValue());
        c5226j.add(new File(e02, (String) wGk.IH4.getValue()).getAbsolutePath());
        Iterator it2 = J02.iterator();
        while (it2.hasNext()) {
            c5226j.add(new File(e02, ((String) wGk.IH4.getValue()) + File.separator + ((String) it2.next())).getAbsolutePath());
        }
        uVar = Result.m66constructorimpl(o.b(c5226j));
        if (!Result.m72isFailureimpl(uVar)) {
            uVar2 = uVar;
        }
        return uVar2;
    }
}
