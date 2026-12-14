package com.incognia.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final class Irx {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f35712b;

    public Irx(Set set) {
        Object m66constructorimpl;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(new Regex(str));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            Regex regex = (Regex) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
            if (regex != null) {
                arrayList.add(regex);
            }
        }
        this.f35712b = arrayList;
    }
}
