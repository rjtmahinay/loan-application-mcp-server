# How to Call the Loan Application MCP Server from Client Side

This guide explains how to connect to and use the Loan Application MCP Server from various MCP clients.

## Server Information

- **Server Name**: `loan-application-mcp-server`
- **Version**: `1.0.0`
- **Deployed URL**: `https://loan-application-mcp-server-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com/`
- **Protocol**: HTTPS/WebSocket (Spring AI MCP WebFlux)

## Server Deployment

The MCP server is deployed and available at:
**https://loan-application-mcp-server-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com/**

### For Local Development
You can also run locally:
```bash
./mvnw spring-boot:run
```
Local server will be available at `http://localhost:8080`

## Client Configuration Options

### 1. Using Cline (VS Code Extension) - DEPLOYED SERVER

Add the server to your Cline MCP settings in VS Code:

1. Open VS Code Settings (Ctrl/Cmd + ,)
2. Search for "Cline MCP"
3. Add this server configuration:

```json
{
  "mcpServers": {
    "loan-application-mcp-server": {
      "command": "node",
      "args": [
        "-e",
        "const { spawn } = require('child_process'); const proc = spawn('curl', ['-s', '-X', 'POST', 'https://loan-application-mcp-server-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com/mcp', '-H', 'Content-Type: application/json', '-d', JSON.stringify(JSON.parse(require('fs').readFileSync('/dev/stdin', 'utf8')))]); proc.stdout.pipe(process.stdout); proc.stderr.pipe(process.stderr);"
      ]
    }
  }
}
```

### 2. Using Claude Desktop - DEPLOYED SERVER

Add to your `claude_desktop_config.json`:

**For Windows:**
Location: `%APPDATA%\Claude\claude_desktop_config.json`

**For macOS:**
Location: `~/Library/Application Support/Claude/claude_desktop_config.json`

**For Linux:**
Location: `~/.config/Claude/claude_desktop_config.json`

```json
{
  "mcpServers": {
    "loan-application-mcp-server": {
      "command": "node",
      "args": [
        "-e",
        "const https = require('https'); const url = require('url'); const server = 'https://loan-application-mcp-server-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com'; process.stdin.on('data', (data) => { const options = { ...url.parse(server + '/mcp'), method: 'POST', headers: { 'Content-Type': 'application/json', 'Content-Length': data.length } }; const req = https.request(options, (res) => { res.pipe(process.stdout); }); req.write(data); req.end(); });"
      ]
    }
  }
}
```

### 3. Using Local Development Setup

For local development, add to your configuration:

```json
{
  "mcpServers": {
    "loan-application-mcp-server-local": {
      "command": "java",
      "args": [
        "-jar", 
        "target/loan-application-mcp-server-0.0.1-SNAPSHOT.jar"
      ],
      "env": {
        "SERVER_PORT": "8080"
      }
    }
  }
}
```

### 3. Using Node.js MCP Client

```javascript
import { Client } from '@modelcontextprotocol/sdk/client/index.js';
import { StdioClientTransport } from '@modelcontextprotocol/sdk/client/stdio.js';

const client = new Client(
  {
    name: "loan-app-client",
    version: "1.0.0"
  },
  {
    capabilities: {
      tools: {}
    }
  }
);

// Connect to the MCP server
const transport = new StdioClientTransport({
  command: 'java',
  args: ['-jar', 'target/loan-application-mcp-server-0.0.1-SNAPSHOT.jar']
});

await client.connect(transport);
```

### 4. Using Python MCP Client

```python
import asyncio
from mcp import Client, StdioServerParameters
from mcp.client.stdio import stdio_client

async def main():
    server_params = StdioServerParameters(
        command="java",
        args=["-jar", "target/loan-application-mcp-server-0.0.1-SNAPSHOT.jar"]
    )
    
    async with stdio_client(server_params) as (read, write):
        async with Client(read, write) as client:
            # Initialize the client
            await client.initialize()
            
            # List available tools
            tools = await client.list_tools()
            print("Available tools:", [tool.name for tool in tools.tools])
            
            # Use a tool
            result = await client.call_tool("get_collateral_types", {})
            print("Result:", result)

if __name__ == "__main__":
    asyncio.run(main())
```

## Available Tools

The MCP server provides 34 tools across 4 service categories:

### Collateral Service Tools (13 tools)
- `create_collateral` - Create new collateral asset
- `create_collateral_with_validation` - Create with validation
- `get_collateral` - Get collateral by ID
- `update_collateral` - Update collateral information
- `delete_collateral` - Delete collateral
- `update_collateral_value` - Update market value
- `get_collateral_types` - Get available types
- `get_collateral_statuses` - Get available statuses
- `get_collaterals_by_status` - Filter by status
- `get_encumbered_collaterals` - Get encumbered collaterals
- `get_collaterals_by_customer` - Get by customer ID
- `get_available_collaterals` - Get available collaterals
- `get_collaterals_by_account` - Get by account ID

### Encumbrance Management Tools (17 tools)
- `create_encumbrance` - Create new encumbrance
- `get_encumbrance` - Get by ID
- `update_encumbrance` - Update information
- `delete_encumbrance` - Delete encumbrance
- `release_encumbrance` - Full release
- `partially_release_encumbrance` - Partial release
- `expire_encumbrances` - Expire eligible ones
- `get_encumbrance_types` - Get available types
- `get_encumbrance_statuses` - Get available statuses
- `get_encumbrances_by_status` - Filter by status
- `get_encumbrances_by_loan` - Get by loan ID
- `get_expired_encumbrances` - Get expired ones
- `get_encumbrances_by_customer` - Get by customer ID
- `get_encumbrances_by_collateral` - Get by collateral ID
- `get_total_encumbered_amount` - Get total amount
- `get_active_encumbrances_by_collateral` - Get active ones

### Auto Loan Valuation Tools (4 tools)
- `appraise_vehicle` - Vehicle appraisal
- `find_comparable_sales` - Find comparable sales
- `calculate_loan_to_value` - Calculate LTV ratio
- `forecast_depreciation` - Depreciation forecast
- `get_vehicle_market_analysis` - Market analysis

### Other Service Tools
- Loan Service Tools (5 tools)
- Credit Bureau Service Tools (4 tools)
- Risk Engine Service Tools (3 tools)

## Example Tool Calls

### Create Collateral
```json
{
  "method": "tools/call",
  "params": {
    "name": "create_collateral",
    "arguments": {
      "customerId": "CUSTOMER-123",
      "accountId": "ACCOUNT-456",
      "type": "VEHICLE",
      "description": "2020 Toyota Camry",
      "estimatedValue": 25000.0,
      "currency": "USD",
      "location": "New York, NY",
      "legalDescription": "Vehicle identification number ABC123XYZ",
      "ownershipDocuments": "Title certificate"
    }
  }
}
```

### Get Collateral Information
```json
{
  "method": "tools/call",
  "params": {
    "name": "get_collateral",
    "arguments": {
      "collateralId": "COLLATERAL-789"
    }
  }
}
```

### Appraise Vehicle
```json
{
  "method": "tools/call",
  "params": {
    "name": "appraise_vehicle",
    "arguments": {
      "vin": "1HGBH41JXMN109186",
      "year": 2020,
      "make": "Toyota",
      "model": "Camry",
      "trim": "LE",
      "mileage": 45000,
      "condition": "GOOD",
      "zipCode": "10001"
    }
  }
}
```

### Create Encumbrance
```json
{
  "method": "tools/call",
  "params": {
    "name": "create_encumbrance",
    "arguments": {
      "collateralId": "COLLATERAL-789",
      "loanId": "LOAN-456",
      "customerId": "CUSTOMER-123",
      "amount": 20000.0,
      "currency": "USD",
      "type": "LIEN",
      "description": "Auto loan lien",
      "priority": 1
    }
  }
}
```

## Error Handling

The server includes graceful error handling. When external services are unavailable, tools return descriptive messages like:

```
"Service temporarily unavailable. Collateral creation for: {customerId=CUSTOMER-123, type=VEHICLE, ...}"
```

## Testing the Connection

### Using curl
```bash
# Test server health
curl -X GET http://localhost:8080/actuator/health

# List available tools (if REST endpoint exists)
curl -X GET http://localhost:8080/mcp/tools
```

### Using MCP Inspector
```bash
npx @modelcontextprotocol/inspector java -jar target/loan-application-mcp-server-0.0.1-SNAPSHOT.jar
```

## Deployment Considerations

### Production Deployment
1. **Docker**: Use the provided Dockerfile for containerization
2. **OpenShift**: Use the deploy.yaml for OpenShift deployment
3. **Environment Variables**: Configure external service URLs via environment variables

### Security
- Ensure proper authentication/authorization for production use
- Configure HTTPS/TLS for secure communication
- Implement rate limiting if needed

## Troubleshooting

### Common Issues
1. **Connection Failed**: Ensure the server is running on port 8080
2. **Tool Not Found**: Verify tool names match exactly (case-sensitive)
3. **Service Unavailable**: Check that external services are accessible
4. **Parameter Errors**: Validate all required parameters are provided

### Debug Mode
Enable debug logging by setting:
```yaml
logging:
  level:
    com.rjtmahinay.mcp: DEBUG
    org.springframework.ai.mcp: DEBUG
```

## Integration Examples

### AI Assistant Integration
The MCP server can be integrated with AI assistants that support MCP, allowing them to:
- Create and manage loan collaterals
- Perform vehicle appraisals
- Manage encumbrances
- Calculate loan-to-value ratios
- Assess risk for loan applications

### Workflow Automation
Use the tools in automated workflows for:
- Loan application processing
- Collateral management workflows
- Risk assessment pipelines
- Valuation processes
