package com.shakebugs.shake.internal.domain.models.crash;

import Ne.a;
import Ne.c;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class CrashThread implements Serializable {

    @a
    @c("is_blamed")
    private boolean blamed;

    @a
    @c("exceptions")
    private List<CrashException> exceptions = new ArrayList();

    @a
    @c(CrashHianalyticsData.THREAD_NAME)
    private String name;

    public List<CrashException> getExceptions() {
        return this.exceptions;
    }

    public String getName() {
        return this.name;
    }

    public boolean isBlamed() {
        return this.blamed;
    }

    public void setBlamed(boolean z5) {
        this.blamed = z5;
    }

    public void setExceptions(List<CrashException> list) {
        this.exceptions = list;
    }

    public void setName(String str) {
        this.name = str;
    }
}
