package com.shakebugs.shake;

import com.shakebugs.shake.actions.ShakeHomeAction;
import com.shakebugs.shake.form.ShakeForm;
import com.shakebugs.shake.internal.C2774o1;
import com.shakebugs.shake.report.ShakeDismissListener;
import com.shakebugs.shake.report.ShakeOpenListener;
import com.shakebugs.shake.report.ShakeSubmitListener;
import com.shakebugs.shake.theme.ShakeTheme;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class ShakeGlobalReportConfiguration {
    private static ShakeDismissListener shakeDismissListener;
    private static ShakeOpenListener shakeOpenListener;
    private static ShakeSubmitListener shakeSubmitListener;
    private static List<String> tags;
    private ShakeForm shakeForm = null;
    private ShakeTheme theme = null;
    private Integer homeSubtitle = null;
    private String homeSubtitleValue = null;
    private ArrayList<ShakeHomeAction> homeActions = null;
    private boolean showFloatingReportButton = false;
    private boolean invokeShakeOnShakeDeviceEvent = true;
    private boolean invokeShakeOnScreenshot = false;
    private boolean invokeShakeOnRightEdgePan = false;
    private boolean screenshotIncluded = true;
    private int shakingThreshold = 600;
    private boolean enableBlackBox = true;
    private boolean enableActivityHistory = true;
    private boolean autoVideoRecording = false;
    private boolean enableSensitiveDataRedaction = true;
    private boolean enableConsoleLogs = true;
    private ShakeScreen defaultScreen = ShakeScreen.NEW;

    private void validateHomeActions() {
        ArrayList<ShakeHomeAction> arrayList = this.homeActions;
        if (arrayList == null || arrayList.size() == 0) {
            this.homeActions = C2774o1.b();
        }
        this.homeActions = C2774o1.a(this.homeActions);
    }

    private void validateHomeSubtitle() {
        if (this.homeSubtitle == null) {
            this.homeSubtitle = Integer.valueOf(R.string.shake_sdk_home_subtitle);
        }
    }

    private void validateShakeForm() {
        ShakeForm shakeForm = this.shakeForm;
        if (shakeForm == null || shakeForm.getComponents().size() == 0) {
            this.shakeForm = C2774o1.a();
        }
        C2774o1.a(this.shakeForm);
    }

    private void validateShakeTheme() {
        if (this.theme == null) {
            this.theme = C2774o1.c();
        }
    }

    public ShakeScreen getDefaultScreen() {
        return this.defaultScreen;
    }

    public ArrayList<ShakeHomeAction> getHomeActions() {
        validateHomeActions();
        return this.homeActions;
    }

    public Integer getHomeSubtitle() {
        validateHomeSubtitle();
        return this.homeSubtitle;
    }

    public String getHomeSubtitleValue() {
        return this.homeSubtitleValue;
    }

    public ShakeDismissListener getShakeDismissListener() {
        return shakeDismissListener;
    }

    public ShakeForm getShakeForm() {
        validateShakeForm();
        return this.shakeForm;
    }

    public ShakeOpenListener getShakeOpenListener() {
        return shakeOpenListener;
    }

    public ShakeSubmitListener getShakeSubmitListener() {
        return shakeSubmitListener;
    }

    public int getShakingThreshold() {
        return this.shakingThreshold;
    }

    public List<String> getTags() {
        return tags;
    }

    public ShakeTheme getTheme() {
        validateShakeTheme();
        return this.theme;
    }

    public boolean isAutoVideoRecording() {
        return this.autoVideoRecording;
    }

    public boolean isConsoleLogsEnabled() {
        return this.enableConsoleLogs;
    }

    public boolean isEnableActivityHistory() {
        return this.enableActivityHistory;
    }

    public boolean isEnableBlackBox() {
        return this.enableBlackBox;
    }

    public boolean isInvokeShakeOnRightEdgePan() {
        return this.invokeShakeOnRightEdgePan;
    }

    public boolean isInvokeShakeOnScreenshot() {
        return this.invokeShakeOnScreenshot;
    }

    public boolean isInvokeShakeOnShakeDeviceEvent() {
        return this.invokeShakeOnShakeDeviceEvent;
    }

    public boolean isScreenshotIncluded() {
        return this.screenshotIncluded;
    }

    public boolean isSensitiveDataRedactionEnabled() {
        return this.enableSensitiveDataRedaction;
    }

    public boolean isShowFloatingReportButton() {
        return this.showFloatingReportButton;
    }

    public abstract void onGlobalConfigurationChanged();

    public abstract void onScreenRecordingConfigurationChanged();

    public abstract void onShakeThresholdConfigurationChanged(int i10);

    public void setAutoVideoRecording(boolean z5) {
        this.autoVideoRecording = z5;
        onScreenRecordingConfigurationChanged();
    }

    public void setConsoleLogsEnabled(boolean z5) {
        this.enableConsoleLogs = z5;
        onGlobalConfigurationChanged();
    }

    public void setDefaultScreen(ShakeScreen shakeScreen) {
        this.defaultScreen = shakeScreen;
    }

    public void setEnableActivityHistory(boolean z5) {
        this.enableActivityHistory = z5;
        onGlobalConfigurationChanged();
    }

    public void setEnableBlackBox(boolean z5) {
        this.enableBlackBox = z5;
        onGlobalConfigurationChanged();
    }

    public void setHomeActions(ArrayList<ShakeHomeAction> arrayList) {
        this.homeActions = arrayList;
        validateHomeActions();
    }

    public void setHomeSubtitle(Integer num) {
        this.homeSubtitle = num;
        validateHomeSubtitle();
    }

    public void setHomeSubtitleValue(String str) {
        this.homeSubtitleValue = str;
    }

    public void setInvokeShakeOnRightEdgePan(boolean z5) {
        this.invokeShakeOnRightEdgePan = z5;
        onGlobalConfigurationChanged();
    }

    public void setInvokeShakeOnScreenshot(boolean z5) {
        this.invokeShakeOnScreenshot = z5;
        onGlobalConfigurationChanged();
    }

    public void setInvokeShakeOnShakeDeviceEvent(boolean z5) {
        this.invokeShakeOnShakeDeviceEvent = z5;
        onGlobalConfigurationChanged();
    }

    public void setScreenshotIncluded(boolean z5) {
        this.screenshotIncluded = z5;
    }

    public void setSensitiveDataRedactionEnabled(boolean z5) {
        this.enableSensitiveDataRedaction = z5;
        onGlobalConfigurationChanged();
    }

    public void setShakeDismissListener(ShakeDismissListener shakeDismissListener2) {
        shakeDismissListener = shakeDismissListener2;
    }

    public void setShakeForm(ShakeForm shakeForm) {
        this.shakeForm = shakeForm;
        validateShakeForm();
    }

    public void setShakeOpenListener(ShakeOpenListener shakeOpenListener2) {
        shakeOpenListener = shakeOpenListener2;
    }

    public void setShakeSubmitListener(ShakeSubmitListener shakeSubmitListener2) {
        shakeSubmitListener = shakeSubmitListener2;
    }

    public void setShakingThreshold(int i10) {
        this.shakingThreshold = i10;
        onShakeThresholdConfigurationChanged(i10);
    }

    public void setShowFloatingReportButton(boolean z5) {
        this.showFloatingReportButton = z5;
        onGlobalConfigurationChanged();
    }

    public void setTags(List<String> list) {
        tags = list;
    }

    public void setTheme(ShakeTheme shakeTheme) {
        this.theme = shakeTheme;
        validateShakeTheme();
    }
}
