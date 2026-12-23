package com.lab.smartcalc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    private MaterialButton btnDegRad;
    private HistoryAdapter historyAdapter;
    private HistoryManager historyManager;
    private LinearLayout panelHistory;
    private ScrollView panelKeypad;
    private RecyclerView rvHistory;
    private TextView tvEmptyHistory;
    private TextView tvExpression;
    private TextView tvResult;
    private final StringBuilder currentExpression = new StringBuilder();
    private final SmartCalcEvaluator evaluator = new SmartCalcEvaluator();
    private final List<HistoryItem> historyList = new ArrayList();
    private boolean isHistoryVisible = false;

    
    protected void onCreate(Bundle savedInstanceState) {
        this.historyManager = new HistoryManager(this);
        if (this.historyManager.isDarkMode()) {
            AppCompatDelegate.setDefaultNightMode(2);
        } else {
            AppCompatDelegate.setDefaultNightMode(1);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeViews();
        setupKeypadListeners();
        setupScientificListeners();
        setupHistorySystem();
        setupTopBarActions();
    }

    private void initializeViews() {
        this.tvExpression = (TextView) findViewById(R.id.tvExpression);
        this.tvResult = (TextView) findViewById(R.id.tvResult);
        this.btnDegRad = findViewById(R.id.btnDegRad);
        this.panelHistory = (LinearLayout) findViewById(R.id.panelHistory);
        this.panelKeypad = (ScrollView) findViewById(R.id.panelKeypad);
        this.rvHistory = findViewById(R.id.rvHistory);
        this.tvEmptyHistory = (TextView) findViewById(R.id.tvEmptyHistory);
    }

    private void setupKeypadListeners() {
        int[] numIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        View.OnClickListener numListener = new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_0(view);
            }
        };
        for (int id : numIds) {
            findViewById(id).setOnClickListener(numListener);
        }
        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_1(view);
            }
        });
        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_2(view);
            }
        });
        findViewById(R.id.btnSubtract).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_3(view);
            }
        });
        findViewById(R.id.btnMultiply).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_4(view);
            }
        });
        findViewById(R.id.btnDivide).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_5(view);
            }
        });
        findViewById(R.id.btnPercent).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_6(view);
            }
        });
        findViewById(R.id.btnPower).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_7(view);
            }
        });
        findViewById(R.id.btnClearAll).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_8(view);
            }
        });
        findViewById(R.id.btnBackspace).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_9(view);
            }
        });
        findViewById(R.id.btnNegate).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_10(view);
            }
        });
        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupKeypadListeners_11(view);
            }
        });
    }

    
    public  void handle_setupKeypadListeners_0(View v) {
        MaterialButton b = (MaterialButton) v;
        this.currentExpression.append(b.getText().toString());
        updateDisplay();
    }

    
    public  void handle_setupKeypadListeners_1(View v) {
        if (this.currentExpression.length() == 0 || isLastCharOperator()) {
            this.currentExpression.append("0.");
        } else {
            this.currentExpression.append(".");
        }
        updateDisplay();
    }

    
    public  void handle_setupKeypadListeners_2(View v) {
        appendOperator("+");
    }

    
    public  void handle_setupKeypadListeners_3(View v) {
        appendOperator("-");
    }

    
    public  void handle_setupKeypadListeners_4(View v) {
        appendOperator("×");
    }

    
    public  void handle_setupKeypadListeners_5(View v) {
        appendOperator("÷");
    }

    
    public  void handle_setupKeypadListeners_6(View v) {
        appendOperator("%");
    }

    
    public  void handle_setupKeypadListeners_7(View v) {
        appendOperator("^");
    }

    
    public  void handle_setupKeypadListeners_8(View v) {
        this.currentExpression.setLength(0);
        this.tvExpression.setText("");
        this.tvResult.setText("0");
    }

    
    public  void handle_setupKeypadListeners_9(View v) {
        if (this.currentExpression.length() > 0) {
            String exp = this.currentExpression.toString();
            if (exp.endsWith("sin(") || exp.endsWith("cos(") || exp.endsWith("tan(") || exp.endsWith("log(") || exp.endsWith("ln(") || exp.endsWith("√(")) {
                int parenIdx = exp.lastIndexOf(40);
                int startIdx = Math.max(0, parenIdx - 3);
                this.currentExpression.delete(startIdx, this.currentExpression.length());
            } else {
                this.currentExpression.deleteCharAt(this.currentExpression.length() - 1);
            }
            updateDisplay();
        }
    }

    
    public  void handle_setupKeypadListeners_10(View v) {
        int length = this.currentExpression.length();
        StringBuilder sb = this.currentExpression;
        if (length == 0) {
            sb.append("-");
        } else {
            sb.append("(-");
        }
        updateDisplay();
    }

    
    public  void handle_setupKeypadListeners_11(View v) {
        calculateAndSave();
    }

    
    public  void handle_setupScientificListeners_0(View v) {
        appendFunction("sin(");
    }

    private void setupScientificListeners() {
        findViewById(R.id.btnSin).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_0(view);
            }
        });
        findViewById(R.id.btnCos).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_1(view);
            }
        });
        findViewById(R.id.btnTan).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_2(view);
            }
        });
        findViewById(R.id.btnLog).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_3(view);
            }
        });
        findViewById(R.id.btnLn).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_4(view);
            }
        });
        findViewById(R.id.btnSqrt).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_5(view);
            }
        });
        findViewById(R.id.btnSquare).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_6(view);
            }
        });
        findViewById(R.id.btnOpenParen).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_7(view);
            }
        });
        findViewById(R.id.btnCloseParen).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupScientificListeners_8(view);
            }
        });
    }

    
    public  void handle_setupScientificListeners_1(View v) {
        appendFunction("cos(");
    }

    
    public  void handle_setupScientificListeners_2(View v) {
        appendFunction("tan(");
    }

    
    public  void handle_setupScientificListeners_3(View v) {
        appendFunction("log(");
    }

    
    public  void handle_setupScientificListeners_4(View v) {
        appendFunction("ln(");
    }

    
    public  void handle_setupScientificListeners_5(View v) {
        appendFunction("√(");
    }

    
    public  void handle_setupScientificListeners_6(View v) {
        appendOperator("^2");
    }

    
    public  void handle_setupScientificListeners_7(View v) {
        this.currentExpression.append("(");
        updateDisplay();
    }

    
    public  void handle_setupScientificListeners_8(View v) {
        this.currentExpression.append(")");
        updateDisplay();
    }

    private void appendFunction(String fn) {
        this.currentExpression.append(fn);
        updateDisplay();
    }

    private void appendOperator(String op) {
        if (this.currentExpression.length() == 0) {
            if (op.equals("-")) {
                this.currentExpression.append(op);
                updateDisplay();
                return;
            }
            return;
        }
        if (isLastCharOperator()) {
            this.currentExpression.deleteCharAt(this.currentExpression.length() - 1);
        }
        this.currentExpression.append(op);
        updateDisplay();
    }

    private boolean isLastCharOperator() {
        if (this.currentExpression.length() == 0) {
            return false;
        }
        char c = this.currentExpression.charAt(this.currentExpression.length() - 1);
        return c == '+' || c == '-' || c == 215 || c == 247 || c == '%' || c == '^';
    }

    private void updateDisplay() {
        this.tvExpression.setText(this.currentExpression.toString());
    }

    private void calculateAndSave() {
        String resultStr;
        String expr = this.currentExpression.toString();
        if (TextUtils.isEmpty(expr)) {
            this.tvResult.setText("0");
            return;
        }
        try {
            double res = this.evaluator.evaluate(expr);
            if (res != ((long) res)) {
                resultStr = String.format("%.6f", Double.valueOf(res)).replaceAll("0+$", "").replaceAll("\\.$", "");
            } else {
                resultStr = String.valueOf((long) res);
            }
            this.tvResult.setText(resultStr);
            this.historyManager.addHistoryItem(expr, resultStr);
            loadHistoryData();
        } catch (ArithmeticException ae) {
            this.tvResult.setText("Math Error: " + ae.getMessage());
        } catch (Exception e) {
            this.tvResult.setText("Syntax Error");
        }
    }

    
    private void setupHistorySystem() {
        this.rvHistory.setLayoutManager(new LinearLayoutManager(this));
        this.historyAdapter = new HistoryAdapter(this.historyList, new HistoryAdapter.OnItemClickListener() {
            @Override // com.lab.smartcalc.HistoryAdapter.OnItemClickListener
            public final void onItemClick(HistoryItem historyItem) {
                MainActivity.this.handle_setupHistorySystem_0(historyItem);
            }
        });
        this.rvHistory.setAdapter(this.historyAdapter);
        loadHistoryData();
        findViewById(R.id.btnClearHistory).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupHistorySystem_1(view);
            }
        });
    }

    
    
    public  void handle_setupHistorySystem_0(HistoryItem item) {
        this.currentExpression.setLength(0);
        this.currentExpression.append(item.getResult());
        updateDisplay();
        this.tvResult.setText(item.getResult());
        toggleHistoryView(false);
        Toast.makeText((Context) this, (CharSequence) ("Loaded " + item.getResult() + " into calculator"), 0).show();
    }

    
    
    public  void handle_setupHistorySystem_1(View v) {
        this.historyManager.clearHistory();
        loadHistoryData();
        Toast.makeText((Context) this, (CharSequence) "Calculation history cleared", 0).show();
    }

    private void loadHistoryData() {
        this.historyList.clear();
        this.historyList.addAll(this.historyManager.getHistory());
        this.historyAdapter.notifyDataSetChanged();
        boolean zIsEmpty = this.historyList.isEmpty();
        TextView textView = this.tvEmptyHistory;
        if (zIsEmpty) {
            textView.setVisibility(0);
            this.rvHistory.setVisibility(8);
        } else {
            textView.setVisibility(8);
            this.rvHistory.setVisibility(0);
        }
    }

    private void setupTopBarActions() {
        this.btnDegRad.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupTopBarActions_0(view);
            }
        });
        findViewById(R.id.btnThemeToggle).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupTopBarActions_1(view);
            }
        });
        findViewById(R.id.btnHistoryToggle).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupTopBarActions_2(view);
            }
        });
    }

    
    
    public  void handle_setupTopBarActions_0(View v) {
        boolean currentMode = this.evaluator.isDegreesMode();
        this.evaluator.setDegreesMode(!currentMode);
        this.btnDegRad.setText(this.evaluator.isDegreesMode() ? "DEG" : "RAD");
        Toast.makeText((Context) this, (CharSequence) ("Angle Mode: " + (this.evaluator.isDegreesMode() ? "Degrees" : "Radians")), 0).show();
    }

    
    public  void handle_setupTopBarActions_1(View v) {
        boolean isDark = this.historyManager.isDarkMode();
        this.historyManager.setDarkMode(!isDark);
        if (!isDark) {
            AppCompatDelegate.setDefaultNightMode(2);
        } else {
            AppCompatDelegate.setDefaultNightMode(1);
        }
    }

    
    public  void handle_setupTopBarActions_2(View v) {
        toggleHistoryView(!this.isHistoryVisible);
    }

    private void toggleHistoryView(boolean showHistory) {
        this.isHistoryVisible = showHistory;
        if (showHistory) {
            this.panelKeypad.setVisibility(8);
            this.panelHistory.setVisibility(0);
            loadHistoryData();
        } else {
            this.panelHistory.setVisibility(8);
            this.panelKeypad.setVisibility(0);
        }
    }
}
