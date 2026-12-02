package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import p204j.C6702n;
import p308nd.C8666a;
import p371q.C10156c0;
import p371q.C10158d;
import p371q.C10164f;
import p371q.C10167g;
import p371q.C10198u;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends C6702n {
    @Override // p204j.C6702n
    @NonNull
    /* JADX INFO: renamed from: c */
    public C10158d mo13622c(@NonNull Context context, AttributeSet attributeSet) {
        return new MaterialAutoCompleteTextView(context, attributeSet);
    }

    @Override // p204j.C6702n
    @NonNull
    /* JADX INFO: renamed from: d */
    public C10164f mo13623d(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p204j.C6702n
    @NonNull
    /* JADX INFO: renamed from: e */
    public C10167g mo13624e(Context context, AttributeSet attributeSet) {
        return new MaterialCheckBox(context, attributeSet);
    }

    @Override // p204j.C6702n
    @NonNull
    /* JADX INFO: renamed from: k */
    public C10198u mo13625k(Context context, AttributeSet attributeSet) {
        return new MaterialRadioButton(context, attributeSet);
    }

    @Override // p204j.C6702n
    @NonNull
    /* JADX INFO: renamed from: o */
    public C10156c0 mo13626o(Context context, AttributeSet attributeSet) {
        return new C8666a(context, attributeSet);
    }
}
