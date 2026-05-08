import requests
from rest_framework.response import Response
from rest_framework.decorators import api_view

# This is a reference for your Django Backend
# It should be placed in your Django project, not the Android app.

@api_view(['POST'])
def initiate_stk_push(request):
    phone_number = request.data.get('phone_number') # Matches Android MpesaRequest
    amount = request.data.get('amount')

    # 1. Get Access Token (Internal function)
    # access_token = get_daraja_token()
    access_token = "YOUR_ACCESS_TOKEN"

    # 2. Setup Payload
    api_url = "https://sandbox.safaricom.co.ke/mpesa/stkpush/v1/processrequest"
    headers = {"Authorization": f"Bearer {access_token}"}

    payload = {
        "BusinessShortCode": "174379", # Sandbox code
        "Password": "GENERATED_PASSWORD",
        "Timestamp": "202604291606",
        "TransactionType": "CustomerPayBillOnline",
        "Amount": amount,
        "PartyA": phone_number,
        "PartyB": "174379",
        "PhoneNumber": phone_number,
        "CallBackURL": "https://yourdomain.com/api/mpesa-callback/",
        "AccountReference": "VukaRental",
        "TransactionDesc": f"Payment by {request.data.get('email', 'uchrismburu@gmail.com')}"
    }

    try:
        response = requests.post(api_url, json=payload, headers=headers)
        return Response(response.json())
    except Exception as e:
        return Response({"status": "error", "message": str(e)}, status=500)
