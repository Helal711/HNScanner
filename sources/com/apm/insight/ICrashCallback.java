package com.apm.insight;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-fd25f6ae73f47ba65cca6d266d3e9b3d3b024ca01ccfa080f0a8dc0e6e77839c */
/* JADX INFO: loaded from: classes.dex */
public interface ICrashCallback {
    void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread);
}
