package com.shakebugs.shake.internal;

import com.shakebugs.shake.report.ShakeFile;
import io.sentry.SentryReplayEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class e8 {
    private List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShakeFile shakeFile = (ShakeFile) it.next();
            if (shakeFile != null && shakeFile.exists() && shakeFile.size() <= SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE) {
                arrayList.add(shakeFile);
            }
        }
        return arrayList;
    }

    private List b(List list) {
        return list.size() >= 10 ? new ArrayList(list.subList(0, 10)) : list;
    }

    public List c(List list) {
        return b(a(list));
    }
}
