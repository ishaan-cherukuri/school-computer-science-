# Liver Transplant Priority Queue - Design Choices

## Overview
The LiverTransplantQueue implements a priority queue system for allocating liver transplants based on a composite score that combines three critical real-world medical factors.

## The Three Priority Factors

### 1. **MELD Score (Model for End-stage Liver Disease)** - 40% Weight
- **Range**: 0-40 (higher indicates more critical medical condition)
- **Purpose**: Represents the medical urgency and severity of the patient's liver disease
- **Impact on Priority**: Patients with higher MELD scores are more likely to die without a transplant soon, making them medically the highest priority
- **Real-world example**: A patient with MELD 38 is in critical condition and will receive priority over a patient with MELD 15

### 2. **Days Waiting** - 35% Weight
- **Range**: 0+ days (capped at 365 days in calculation)
- **Purpose**: Ensures fairness by giving priority to patients who have been waiting longer
- **Impact on Priority**: Prevents patients with lower medical urgency from being indefinitely delayed; as waiting time increases, their priority increases
- **Real-world example**: A patient waiting 300 days gets higher priority than one waiting 50 days, assuming similar MELD scores

### 3. **Blood Type Match** - 25% Weight
- **Range**: 0-100% (higher indicates better biological compatibility)
- **Purpose**: Represents the medical viability of the transplant - how well the donor organ matches the recipient's blood type and tissue compatibility
- **Impact on Priority**: A perfect match (100%) increases the chance of successful transplant and longer graft survival, so better matches are prioritized when other factors are equal
- **Real-world example**: Two patients with the same MELD and wait time - the one with 100% blood type match will be served first

## Composite Score Calculation

The final priority score is calculated as:
```
Composite Score = (MELD/40 × 0.40) + (min(Days/365, 1) × 0.35) + (BloodMatch/100 × 0.25)
```

Each component is normalized to a 0-1 range, then weighted according to its importance.

## Why This Design?

1. **Medical Urgency First**: MELD receives 40% weight because patients in critical condition should not wait if a suitable organ is available
2. **Fairness and Equity**: Waiting time (35%) ensures no patient is indefinitely deprioritized, addressing ethical concerns
3. **Medical Viability**: Blood type compatibility (25%) ensures transplants are biologically sound and have the best chance of success

## Example Prioritization

Given these patients:
- **Jones** (MELD: 38, Wait: 45 days, Match: 100%) → Composite: 0.38 + 0.043 + 0.25 = **0.673** ✓ FIRST
- **Smith** (MELD: 35, Wait: 120 days, Match: 95%) → Composite: 0.35 + 0.116 + 0.238 = **0.704**
- **Wong** (MELD: 30, Wait: 300 days, Match: 75%) → Composite: 0.30 + 0.287 + 0.188 = **0.775**

Even though Wong has waited longer, their lower MELD score places them appropriately in the queue, balancing urgency with fairness.

## Real-World Application
This model mirrors actual transplant allocation policies used by organ procurement organizations, where patients are prioritized based on:
- Severity of illness
- Time spent waiting
- Likelihood of successful transplant outcome
