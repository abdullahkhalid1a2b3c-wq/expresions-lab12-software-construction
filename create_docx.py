from docx import Document
from docx.shared import Pt, RGBColor
import datetime

doc = Document('Lab 12 - Representing Expressions.docx')

# Add a page break before solution section
doc.add_page_break()

# Solution heading
heading = doc.add_heading('Solution', level=1)

# Student metadata
h_meta = doc.add_heading('Student Information', level=2)

meta_items = [
    ('Name:', 'Muhammad Abdullah Khalid'),
    ('CMS ID:', '509741'),
    ('Class:', 'BESE-15B'),
    ('Institution:', 'NUST SEECS'),
    ('Course:', 'SE-314: Software Construction'),
    ('Instructor:', 'Dr. Sidra Sultana'),
    ('Lab Engineer:', 'Mr. Aftab Farooq'),
    ('Date:', datetime.date.today().strftime('%B %d, %Y')),
]
for label, value in meta_items:
    p = doc.add_paragraph()
    run_label = p.add_run(label + ' ')
    run_label.bold = True
    run_label.font.size = Pt(11)
    run_value = p.add_run(value)
    run_value.font.size = Pt(11)

# ADT Design Summary
doc.add_heading('ADT Design Summary', level=2)

def add_subheading(doc, text):
    p = doc.add_paragraph()
    run = p.add_run(text)
    run.bold = True
    run.font.size = Pt(12)
    run.font.color.rgb = RGBColor(0, 51, 102)
    return p

# Datatype Definition
add_subheading(doc, '1. Datatype Definition')
doc.add_paragraph(
    'The Expression ADT is defined as an immutable, recursive abstract syntax tree with four variants:'
)
code_para = doc.add_paragraph()
run = code_para.add_run('''Expression = Number(value: double)
           + Variable(name: String)
           + Plus(left: Expression, right: Expression)
           + Times(left: Expression, right: Expression)''')
run.font.name = 'Consolas'
run.font.size = Pt(10)

# Grouping & Numeric Equality Spec
add_subheading(doc, '2. Grouping & Numeric Equality Specification')
doc.add_paragraph(
    '• Structural equality requires same variant, same subexpressions in same order (left-to-right).\n'
    '• Grouping is preserved: (3 + 4) + 5 \u2260 3 + (4 + 5) because the AST structure differs.\n'
    '• Order is preserved: 1 + x \u2260 x + 1.\n'
    '• Numeric equivalence: 1 == 1.000, 0 == -0.0 (using Double.compare after -0.0 normalization).\n'
    '• equals() uses instanceof; hashCode() does NOT use instanceof.\n'
    '• Concrete syntax (parentheses, whitespace) is NOT stored in the AST.'
)

# Abstraction Function Summary
add_subheading(doc, '3. Abstraction Functions (AF)')
doc.add_paragraph('Each concrete variant has an explicit AF documented in its class Javadoc:')
af_items = [
    ('Number(v)', 'The mathematical constant v, with -0.0 normalized to 0.0.'),
    ('Variable(n)', 'The mathematical variable named n (case-sensitive, [A-Za-z]+).'),
    ('Plus(l, r)', 'The mathematical sum of the expressions represented by l and r.'),
    ('Times(l, r)', 'The mathematical product of the expressions represented by l and r.'),
]
for variant, af in af_items:
    p = doc.add_paragraph(style='List Paragraph')
    run_var = p.add_run(variant + ': ')
    run_var.bold = True
    run_var.font.name = 'Consolas'
    run_var.font.size = Pt(10)
    run_af = p.add_run(af)
    run_af.font.size = Pt(10)

# Representation Invariant Summary
add_subheading(doc, '4. Representation Invariants (RI)')
doc.add_paragraph('Each concrete variant enforces its RI via private checkRep() called at end of constructor:')
ri_items = [
    ('Number', 'value is a double; if value == 0.0 then it is exactly 0.0 (not -0.0).'),
    ('Variable', 'name is non-null, non-empty, matches regex [A-Za-z]+.'),
    ('Plus', 'left \u2260 null, right \u2260 null; both are immutable Expression objects.'),
    ('Times', 'left \u2260 null, right \u2260 null; both are immutable Expression objects.'),
]
for variant, ri in ri_items:
    p = doc.add_paragraph(style='List Paragraph')
    run_var = p.add_run(variant + ': ')
    run_var.bold = True
    run_var.font.name = 'Consolas'
    run_var.font.size = Pt(10)
    run_ri = p.add_run(ri)
    run_ri.font.size = Pt(10)

# Safety from Rep Exposure Summary
add_subheading(doc, '5. Safety from Rep Exposure')
doc.add_paragraph(
    'All fields are private and final. Number.value is a primitive double. Variable.name is an immutable String. '
    'Plus.left/right and Times.left/right are references to immutable Expression objects. '
    'No mutator methods exist. Accessors return primitives or immutable objects only. '
    'The Expression interface exposes no mutable state. All concrete classes are final.'
)

# Source Code
doc.add_heading('Source Code', level=2)

def add_code_section(doc, title, filepath):
    add_subheading(doc, title)
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()
    p = doc.add_paragraph()
    run = p.add_run(content)
    run.font.name = 'Consolas'
    run.font.size = Pt(8.5)

src_dir = 'E:/sc-lab12-expressions/src/expressivo'
test_dir = 'E:/sc-lab12-expressions/test/expressivo'

for fname in ['Expression.java', 'Number.java', 'Variable.java', 'Plus.java', 'Times.java', 'Main.java']:
    add_code_section(doc, fname, src_dir + '/' + fname)

add_code_section(doc, 'ExpressionTest.java', test_dir + '/ExpressionTest.java')

# Console Output
doc.add_heading('Console Output & Test Results', level=2)

add_subheading(doc, 'Main.java Execution Output')
main_output = '''================================================================
  Expression AST Demo - Muhammad Abdullah Khalid (CMS: 509741)
================================================================

--- 1. AST Creation and toString() ---

Number(1):        1
Number(1.000):    1
Number(1.5):      1.5
Number(0):        0
Number(-0.0):     0
Variable('x'):    x
Variable('y'):    y

1 + x:                    (1 + x)
x + 1:                    (x + 1)
2 * y:                    (2 * y)
(3 + 4) + 5:              ((3 + 4) + 5)
3 + (4 + 5):              (3 + (4 + 5))
(2 * x) + (3 * y):        ((2 * x) + (3 * y))

--- 2. Structural Equality (equals) ---

e1 = 1 + x
e2 = 1 + x
e1.equals(e2):            true  (expected: true)

e3 = 1 + x
e4 = 1.000 + x
e3.equals(e4):            true  (expected: true)

e5 = 1 + x
e6 = x + 1
e5.equals(e6):            false  (expected: false)

e7 = (3 + 4) + 5
e8 = 3 + (4 + 5)
e7.equals(e8):            false  (expected: false)

e9 = 2 * x
e10 = 2 + x
e9.equals(e10):           false  (expected: false)

e1.equals(null):          false  (expected: false)
e1.equals("1 + x"):      false  (expected: false)

--- 3. hashCode() Consistency ---

e1 (1 + x) hashCode:      -1106217769
e2 (1 + x) hashCode:      -1106217769
Equal? true  (expected: true)

e3 (1 + x) hashCode:      -1106217769
e4 (1.000 + x) hashCode:  -1106217769
Equal? true  (expected: true)

e5 (1 + x) hashCode:      -1106217769
e6 (x + 1) hashCode:      1072726759
Equal? false  (expected: false - different order)

e7 ((3+4)+5) hashCode:    1612352480
e8 (3+(4+5)) hashCode:    -1023612738
Equal? false  (expected: false - different grouping)

Number(0) hashCode:       0
Number(-0.0) hashCode:    0
Equal? true  (expected: true)

================================================================
  Demo Complete
================================================================'''
p = doc.add_paragraph()
run = p.add_run(main_output)
run.font.name = 'Consolas'
run.font.size = Pt(8.5)

add_subheading(doc, 'JUnit 5 Test Execution Results')
test_output = '''Test run finished after 215 ms
[        10 containers found      ]
[         0 containers skipped    ]
[        10 containers started    ]
[         0 containers aborted    ]
[        10 containers successful ]
[         0 containers failed     ]
[        49 tests found           ]
[         0 tests skipped         ]
[        49 tests started         ]
[         0 tests aborted         ]
[        49 tests successful      ]
[         0 tests failed          ]'''
p = doc.add_paragraph()
run = p.add_run(test_output)
run.font.name = 'Consolas'
run.font.size = Pt(8.5)

# Save
output_path = 'E:/sc-lab12-expressions/Lab12_509741_MuhammadAbdullahKhalid.docx'
doc.save(output_path)
print(f'Saved to {output_path}')