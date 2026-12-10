package com.apm.insight;

import com.box.androidsdk.content.requests.BoxRequestEvent;

/* JADX INFO: compiled from: r8-map-id-fd25f6ae73f47ba65cca6d266d3e9b3d3b024ca01ccfa080f0a8dc0e6e77839c */
/* JADX INFO: loaded from: classes.dex */
public enum CrashType {
    LAUNCH("launch"),
    JAVA("java"),
    NATIVE("native"),
    ASAN("asan"),
    TSAN("tsan"),
    ANR("anr"),
    BLOCK("block"),
    ENSURE("ensure"),
    DART("dart"),
    CUSTOM_JAVA("custom_java"),
    OOM("oom"),
    ALL(BoxRequestEvent.STREAM_TYPE_ALL);

    private String mName;

    CrashType(String str) {
        this.mName = str;
    }

    public final String getName() {
        return this.mName;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return getName();
    }
}
