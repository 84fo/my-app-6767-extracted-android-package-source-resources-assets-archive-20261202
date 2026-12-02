package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import p371q.InterfaceC10185n0;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC10185n0 f1150a;

    public FitWindowsLinearLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        InterfaceC10185n0 interfaceC10185n0 = this.f1150a;
        if (interfaceC10185n0 != null) {
            interfaceC10185n0.m40745a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(InterfaceC10185n0 interfaceC10185n0) {
        this.f1150a = interfaceC10185n0;
    }
}
