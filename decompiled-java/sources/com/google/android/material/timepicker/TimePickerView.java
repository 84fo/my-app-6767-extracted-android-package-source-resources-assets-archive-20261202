package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p217jc.C6837f;
import p217jc.C6839h;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: A */
    public final Chip f10785A;

    /* JADX INFO: renamed from: B */
    public final ClockHandView f10786B;

    /* JADX INFO: renamed from: C */
    public final ClockFaceView f10787C;

    /* JADX INFO: renamed from: D */
    public final MaterialButtonToggleGroup f10788D;

    /* JADX INFO: renamed from: E */
    public final View.OnClickListener f10789E;

    /* JADX INFO: renamed from: z */
    public final Chip f10790z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$a */
    public class ViewOnClickListenerC2737a implements View.OnClickListener {
        public ViewOnClickListenerC2737a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m13661E(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$b */
    public class C2738b extends GestureDetector.SimpleOnGestureListener {
        public C2738b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m13662F(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$c */
    public class ViewOnTouchListenerC2739c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GestureDetector f10793a;

        public ViewOnTouchListenerC2739c(GestureDetector gestureDetector) {
            this.f10793a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f10793a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$d */
    public interface InterfaceC2740d {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$e */
    public interface InterfaceC2741e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ InterfaceC2741e m13661E(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ InterfaceC2740d m13662F(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final void m13663G() {
        this.f10790z.setTag(C6837f.f26433K, 12);
        this.f10785A.setTag(C6837f.f26433K, 10);
        this.f10790z.setOnClickListener(this.f10789E);
        this.f10785A.setOnClickListener(this.f10789E);
        this.f10790z.setAccessibilityClassName("android.view.View");
        this.f10785A.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: H */
    public final void m13664H() {
        ViewOnTouchListenerC2739c viewOnTouchListenerC2739c = new ViewOnTouchListenerC2739c(new GestureDetector(getContext(), new C2738b()));
        this.f10790z.setOnTouchListener(viewOnTouchListenerC2739c);
        this.f10785A.setOnTouchListener(viewOnTouchListenerC2739c);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f10785A.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10789E = new ViewOnClickListenerC2737a();
        LayoutInflater.from(context).inflate(C6839h.f26486l, this);
        this.f10787C = (ClockFaceView) findViewById(C6837f.f26456k);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C6837f.f26459n);
        this.f10788D = materialButtonToggleGroup;
        materialButtonToggleGroup.m12585b(new MaterialButtonToggleGroup.InterfaceC2634d() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC2634d
            /* JADX INFO: renamed from: a */
            public final void mo12610a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.f10808a.getClass();
            }
        });
        this.f10790z = (Chip) findViewById(C6837f.f26462q);
        this.f10785A = (Chip) findViewById(C6837f.f26460o);
        this.f10786B = (ClockHandView) findViewById(C6837f.f26457l);
        m13664H();
        m13663G();
    }
}
