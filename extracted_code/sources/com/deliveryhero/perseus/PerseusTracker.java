package com.deliveryhero.perseus;

import com.deliveryhero.perseus.optin.codegen.PerseusEventFactory;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/PerseusTracker;", "", "track", "", "event", "Lcom/deliveryhero/perseus/PerseusEvent;", "eventFactory", "Lcom/deliveryhero/perseus/optin/codegen/PerseusEventFactory;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusTracker {
    void track(PerseusEvent event);

    void track(PerseusEventFactory eventFactory);
}
