package org.chromium.net.impl;

import android.net.http.CallbackException;
import android.net.http.HttpException;
import android.net.http.NetworkException;
import android.net.http.QuicException;
import mi.C4315u0;
import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;

/* loaded from: classes4.dex */
class CronetExceptionTranslationUtils {

    public interface CronetWork<T, E extends Exception> {
        T run() throws Exception;
    }

    private CronetExceptionTranslationUtils() {
    }

    public static <T, E extends Exception> T executeTranslatingCronetExceptions(CronetWork<T, E> cronetWork, Class<E> cls) throws CronetException, Exception {
        try {
            return cronetWork.run();
        } catch (Exception e10) {
            if (isUncheckedAndroidCronetException(e10)) {
                throw translateUncheckedAndroidCronetException(e10);
            }
            if (isCheckedAndroidCronetException(e10)) {
                throw translateCheckedAndroidCronetException(e10);
            }
            if (cls.isInstance(e10)) {
                throw e10;
            }
            throw e10;
        }
    }

    public static boolean isCheckedAndroidCronetException(Exception exc) {
        return C4315u0.f(exc);
    }

    public static boolean isUncheckedAndroidCronetException(Exception exc) {
        return C4315u0.e(exc);
    }

    public static CronetException translateCheckedAndroidCronetException(Exception exc) {
        if (!isCheckedAndroidCronetException(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (C4315u0.d(exc)) {
            return new AndroidQuicExceptionWrapper((QuicException) exc);
        }
        if (exc instanceof NetworkException) {
            return new AndroidNetworkExceptionWrapper((NetworkException) exc);
        }
        if (exc instanceof CallbackException) {
            return new AndroidCallbackExceptionWrapper((CallbackException) exc);
        }
        if (C4315u0.f(exc)) {
            return new AndroidHttpExceptionWrapper((HttpException) exc);
        }
        throw new UnsupportedOperationException("Checked exception translation discrepancy", exc);
    }

    public static RuntimeException translateUncheckedAndroidCronetException(Exception exc) {
        if (!isUncheckedAndroidCronetException(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (!C4315u0.e(exc)) {
            throw new UnsupportedOperationException("Unchecked exception translation discrepancy", exc);
        }
        InlineExecutionProhibitedException inlineExecutionProhibitedException = new InlineExecutionProhibitedException();
        inlineExecutionProhibitedException.initCause(exc);
        return inlineExecutionProhibitedException;
    }
}
