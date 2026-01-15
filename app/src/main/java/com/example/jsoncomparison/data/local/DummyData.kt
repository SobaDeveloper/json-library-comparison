package com.example.jsoncomparison.data.local

object DummyData {
    val freeUserJson = """
{
  "user_id": "usr_99999",
  "username": "jane_smith",
  "email": "jane@example.com",
  "account": {
    "type": "free",
    "account_id": "acc_11111",
    "created_at": "2024-12-01T08:00:00Z",
    "trial_days_left": 14
  }
}
""".trimIndent()

    val premiumUserJson = """
{
  "user_id": "usr_12345",
  "username": "john_doe",
  "email": "john@example.com",
  "account": {
    "type": "premium",
    "account_id": "acc_67890",
    "created_at": "2024-01-15T10:30:00Z",
    "subscription_tier": "gold",
    "renewal_date": "2025-01-15T10:30:00Z"
  }
}
""".trimIndent()

    val enterpriseUserJson = """
{
  "user_id": "usr_88888",
  "username": "admin_corp",
  "email": "admin@bigcorp.com",
  "account": {
    "type": "enterprise",
    "account_id": "acc_22222",
    "created_at": "2023-06-15T12:00:00Z",
    "company_name": "Big Corp Inc.",
    "seat_count": 500
  }
}
""".trimIndent()
}