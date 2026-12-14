package com.checkout.components.core.common.components;

import A.B;
import K8.c;
import U.m;
import W7.b;
import com.checkout.components.interfaces.component.CardScanner;
import com.checkout.components.interfaces.component.CardScannerProvider;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryEvent;
import j0.f;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000 &2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001'B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u0012\u0004\b \u0010!R\u001d\u0010%\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\f¨\u0006("}, d2 = {"Lcom/checkout/components/core/common/components/DynamicCheckoutCardScannerProvider;", "Lkotlin/Function0;", "Lcom/checkout/components/interfaces/component/CardScanner;", "LK8/c;", SentryEvent.JsonKeys.LOGGER, "", "key", "Ljava/lang/ClassLoader;", "classLoader", "<init>", "(LK8/c;Ljava/lang/String;Ljava/lang/ClassLoader;)V", "loadScanner", "()Lcom/checkout/components/interfaces/component/CardScanner;", "", "Lcom/checkout/components/interfaces/component/CardScannerProvider;", "iterator", "findScanner", "(Ljava/util/Iterator;)Lcom/checkout/components/interfaces/component/CardScanner;", "", "safeHasNext", "(Ljava/util/Iterator;)Ljava/lang/Boolean;", "safeScanner", "", UiComponentContainer.RESULT_ERROR, "", "logIterationAborted", "(Ljava/lang/Throwable;)V", "logProviderFailedToLoad", "invoke", "LK8/c;", "Ljava/lang/String;", "Ljava/lang/ClassLoader;", "getClassLoader$annotations", "()V", "scanner$delegate", "Lkotlin/Lazy;", "getScanner", "scanner", "Companion", "W7/b", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DynamicCheckoutCardScannerProvider implements Function0<CardScanner> {
    public static final int $stable = 8;
    public static final String CHECKOUT_CARD_SCANNER = "checkout-card-scanner";
    public static final b Companion = new b();
    private final ClassLoader classLoader;
    private final String key;
    private final c logger;

    /* renamed from: scanner$delegate, reason: from kotlin metadata */
    private final Lazy scanner;

    public DynamicCheckoutCardScannerProvider(c logger, String key, ClassLoader classLoader) {
        Intrinsics.d(logger, "logger");
        Intrinsics.d(key, "key");
        this.logger = logger;
        this.key = key;
        this.classLoader = classLoader;
        this.scanner = LazyKt.lazy(new m(9, this));
    }

    private final CardScanner findScanner(Iterator<? extends CardScannerProvider> iterator) {
        CardScanner safeScanner;
        do {
            Boolean safeHasNext = safeHasNext(iterator);
            if (safeHasNext == null || !safeHasNext.booleanValue()) {
                return null;
            }
            safeScanner = safeScanner(iterator);
        } while (safeScanner == null);
        return safeScanner;
    }

    private static /* synthetic */ void getClassLoader$annotations() {
    }

    private final CardScanner getScanner() {
        return (CardScanner) this.scanner.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardScanner loadScanner() {
        ClassLoader classLoader = this.classLoader;
        if (classLoader == null) {
            classLoader = CardScannerProvider.class.getClassLoader();
        }
        Iterator<? extends CardScannerProvider> it = ServiceLoader.load(CardScannerProvider.class, classLoader).iterator();
        Intrinsics.c(it, "iterator(...)");
        return findScanner(it);
    }

    private final void logIterationAborted(Throwable error) {
        c cVar = this.logger;
        String message = error.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        c.c(cVar, "service_loader_has_next_threw", "ServiceLoaderError", message, k.X(error), 16);
    }

    private final void logProviderFailedToLoad(Throwable error) {
        Throwable cause = error.getCause();
        String B10 = cause != null ? B.B(" | caused by ", cause.getClass().getName(), ": ", cause.getMessage()) : null;
        if (B10 == null) {
            B10 = "";
        }
        c cVar = this.logger;
        String simpleName = error.getClass().getSimpleName();
        String message = error.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        StringBuilder p10 = f.p("[", simpleName, "] ", message, ". Cause info: ");
        p10.append(B10);
        c.c(cVar, "component_failed_to_load", "ServiceLoaderError", p10.toString(), k.X(error), 16);
    }

    private final Boolean safeHasNext(Iterator<? extends CardScannerProvider> iterator) {
        try {
            return Boolean.valueOf(iterator.hasNext());
        } catch (ServiceConfigurationError e10) {
            logIterationAborted(e10);
            return null;
        }
    }

    private final CardScanner safeScanner(Iterator<? extends CardScannerProvider> iterator) {
        try {
            CardScannerProvider next = iterator.next();
            if (!Intrinsics.areEqual(next.getKey(), this.key)) {
                next = null;
            }
            CardScannerProvider cardScannerProvider = next;
            if (cardScannerProvider != null) {
                return cardScannerProvider.create();
            }
            return null;
        } catch (Exception e10) {
            logProviderFailedToLoad(e10);
            return null;
        } catch (ServiceConfigurationError e11) {
            logProviderFailedToLoad(e11);
            return null;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public CardScanner invoke() {
        return getScanner();
    }

    public /* synthetic */ DynamicCheckoutCardScannerProvider(c cVar, String str, ClassLoader classLoader, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i10 & 2) != 0 ? CHECKOUT_CARD_SCANNER : str, (i10 & 4) != 0 ? null : classLoader);
    }
}
