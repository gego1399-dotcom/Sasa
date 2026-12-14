package com.shakebugs.shake.internal;

import Em.InterfaceC0301f;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import gl.InterfaceC3447i;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public interface n9 {
    InterfaceC0301f a(ShakeReport shakeReport);

    InterfaceC0301f a(File file);

    InterfaceC3447i a(String str);

    Object a(String str, long j10, Continuation continuation);

    Object a(String str, String str2, String str3, Continuation continuation);

    Object a(String str, String str2, Continuation continuation);

    Object a(String str, Continuation continuation);

    Object a(Continuation continuation);

    InterfaceC0301f b(File file);

    InterfaceC3447i b();

    InterfaceC3447i b(String str);

    Object b(String str, String str2, Continuation continuation);

    Object b(String str, Continuation continuation);

    Object b(Continuation continuation);

    InterfaceC3447i c();

    Object c(Continuation continuation);

    InterfaceC3447i d();

    Object d(Continuation continuation);

    Object e(Continuation continuation);
}
