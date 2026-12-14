package com.incognia.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class lj {
    public static String W() {
        String str;
        Object m66constructorimpl;
        if (!CnH.b(CnH.f35271b, 26, 0, 2)) {
            return null;
        }
        Context context = OQ.f36095b;
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null || (str = applicationInfo.sourceDir) == null) {
            return null;
        }
        File file = new File(str);
        try {
            Result.Companion companion = Result.INSTANCE;
            ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
            try {
                String obj = Files.readSymbolicLink(Paths.get(((String) wGk.cE.getValue()) + open.getFd(), new String[0])).toString();
                open.close();
                m66constructorimpl = Result.m66constructorimpl(obj);
            } finally {
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }

    public static N8 b() {
        Object m66constructorimpl;
        Object m66constructorimpl2;
        Context context;
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                context = OQ.f36095b;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        m66constructorimpl2 = Result.m66constructorimpl(applicationInfo != null ? applicationInfo.sourceDir : null);
        if (Result.m72isFailureimpl(m66constructorimpl2)) {
            m66constructorimpl2 = null;
        }
        m66constructorimpl = Result.m66constructorimpl(new N8((String) m66constructorimpl2, W()));
        return (N8) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }
}
