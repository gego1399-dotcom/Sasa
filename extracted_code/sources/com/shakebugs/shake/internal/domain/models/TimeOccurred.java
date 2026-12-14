package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class TimeOccurred implements Serializable {

    @a
    @c("time_occurred")
    protected String timeOccurred;

    public String getTimeOccurred() {
        return this.timeOccurred;
    }

    public void setTimeOccurred(String str) {
        this.timeOccurred = str;
    }
}
