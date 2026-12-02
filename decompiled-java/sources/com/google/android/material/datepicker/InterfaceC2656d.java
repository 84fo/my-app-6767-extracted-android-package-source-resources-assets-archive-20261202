package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Collection;
import p549x2.C12774c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.d */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2656d<S> extends Parcelable {
    @NonNull
    /* JADX INFO: renamed from: O0 */
    String m12956O0(@NonNull Context context);

    @NonNull
    /* JADX INFO: renamed from: O1 */
    String m12957O1(Context context);

    /* JADX INFO: renamed from: O2 */
    boolean m12958O2();

    /* JADX INFO: renamed from: U0 */
    int m12959U0(Context context);

    @NonNull
    /* JADX INFO: renamed from: U1 */
    Collection<C12774c<Long, Long>> m12960U1();

    @NonNull
    /* JADX INFO: renamed from: W2 */
    Collection<Long> m12961W2();

    /* JADX INFO: renamed from: d3 */
    S m12962d3();

    /* JADX INFO: renamed from: m3 */
    void m12963m3(long j10);

    @NonNull
    /* JADX INFO: renamed from: y2 */
    View m12964y2(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, @NonNull C2653a c2653a, @NonNull AbstractC2669q<S> abstractC2669q);
}
